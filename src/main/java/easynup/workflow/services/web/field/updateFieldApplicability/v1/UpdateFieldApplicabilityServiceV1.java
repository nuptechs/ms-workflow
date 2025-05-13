package easynup.workflow.services.web.field.updateFieldApplicability.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.FieldApplicability;
import easynup.workflow.persistence.entities.FieldPermission;
import easynup.workflow.persistence.entities.Tracker;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateFieldApplicabilityServiceV1 extends BaseService {

    /**
     * Handles the process of updating field applicability based on the provided parameters.
     * This method allows a field to be either globally applicable to all trackers or
     * customized for a specific set of trackers.
     *
     * @param params the parameters containing the field UID, applicability type (global or custom),
     *               and the list of tracker UIDs to which the field applies if not globally applicable
     * @throws BusinessException if the parameters are invalid (e.g., custom tracker UIDs provided for a globally
     *                           applicable field, unknown field UID, or unknown tracker UIDs)
     */
    @Transactional
    public void handle(UpdateFieldApplicabilityParamsV1 params) {

        // Check params
        if (Boolean.TRUE.equals(params.getAllTrackers())) {
            if (CollectionUtils.isNotEmpty(params.getTrackersUid())) {
                throw new BusinessException(CANNOT_ASSIGN_CUSTOM_TRACKERS_FOR_GLOBALLY_APPLICABLE_FIELD.name());
            }
        }

        // Find the field
        Field field = findByUid(Field.class, params.getFieldUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

        // Validate
        if (field.getDeletedDate() != null)
            throw new BusinessException(FIELD_NOT_FOUND.name());

        // Find the trackers
        List<Tracker> trackers = em().createQuery("""
                        FROM       Tracker
                        WHERE      deletedDate IS NULL AND scope = :scope
                        ORDER BY   position ASC
                        """, Tracker.class)
                .setParameter("scope", field.getScope())
                .getResultList();

        // Index trackers by UID
        Map<Long, Tracker> trackerMap = trackers.stream()
                .collect(Collectors.toMap(
                        Tracker::getUid,
                        Function.identity()
                ));

        // Check for invalid tracker UIDs in the params
        if (CollectionUtils.isNotEmpty(params.getTrackersUid())) {
            boolean allTrackersValid = params.getTrackersUid().stream()
                    .allMatch(trackerMap::containsKey);

            if (!allTrackersValid) {
                throw new BusinessException(TRACKER_NOT_FOUND.name());
            }
        }

        // Find current customizations
        List<FieldApplicability> customizations = em().createQuery("""
                        FROM            FieldApplicability
                        LEFT JOIN FETCH FieldApplicability.tracker
                        WHERE           field = :field
                        """, FieldApplicability.class)
                .setParameter("field", field)
                .getResultList();

        // Index customizations by tracker UID
        Map<Long, FieldApplicability> customizationMap = customizations.stream()
                .collect(Collectors.toMap(
                        c -> c.getTracker().getUid(),
                        Function.identity()
                ));

        // Case 1: If `allTrackers`, update the field entity and delete all existing customizations
        if (Boolean.TRUE.equals(params.getAllTrackers())) {
            field.setAllTrackers(true);
            field.merge();
            em().createQuery("""
                        DELETE FROM FieldApplicability
                        WHERE       field = :field
                        """, FieldApplicability.class)
                    .setParameter("field", field)
                    .executeUpdate();
        }

        // Case 2: If not `allTrackers`, update the field entity (clear the flag) and sync the customizations,
        // inserting new ones and deleting the ones that are no longer applicable
        else {
            field.setAllTrackers(false);
            field.merge();

            // Deleting the ones that are no longer applicable
            for (FieldApplicability customization : customizations) {
                boolean isApplicable = params.getTrackersUid().contains(customization.getTracker().getUid());
                if (!isApplicable) {

                    // Remove the field applicability to the tracker
                    customization.remove();

                    // Remove the field permissions associated to the tracker
                    em().createQuery("""
                                    DELETE FROM FieldPermission
                                    WHERE       field = :field
                                                AND tracker = :tracker
                                    """, FieldPermission.class)
                            .setParameter("field", field)
                            .setParameter("tracker", customization.getTracker())
                            .executeUpdate();
                }
            }

            // Inserting new ones
            for (Long trackerUid : params.getTrackersUid()) {
                if (!customizationMap.containsKey(trackerUid)) {
                    FieldApplicability customization = new FieldApplicability();
                    customization.setField(field);
                    customization.setTracker(trackerMap.get(trackerUid));
                    customization.persist();
                }
            }
        }
    }
}