package easynup.workflow.services.web.status.updateStatusApplicability.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.FieldPermission;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusApplicability;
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
public class UpdateStatusApplicabilityServiceV1 extends BaseService {

    @Transactional
    public void handle(UpdateStatusApplicabilityParamsV1 params) {

        // Check params
        if (Boolean.TRUE.equals(params.getAllTrackers())) {
            if (CollectionUtils.isNotEmpty(params.getTrackersUid())) {
                throw new BusinessException(CANNOT_ASSIGN_CUSTOM_TRACKERS_FOR_GLOBALLY_APPLICABLE_STATUS.name());
            }
        }

        // Find the status
        Status status = findByUid(Status.class, params.getStatusUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Validate
        if (status.getDeletedDate() != null)
            throw new BusinessException(STATUS_NOT_FOUND.name());

        // Find the trackers
        List<Tracker> trackers = em().createQuery("""
                        FROM       Tracker
                        WHERE      deletedDate IS NULL AND scope = :scope
                        ORDER BY   position ASC
                        """, Tracker.class)
                .setParameter("scope", status.getScope())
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
        List<StatusApplicability> customizations = em().createQuery("""
                        FROM            StatusApplicability
                        LEFT JOIN FETCH StatusApplicability.tracker
                        WHERE           status = :status
                        """, StatusApplicability.class)
                .setParameter("status", status)
                .getResultList();

        // Index customizations by tracker UID
        Map<Long, StatusApplicability> customizationMap = customizations.stream()
                .collect(Collectors.toMap(
                        c -> c.getTracker().getUid(),
                        Function.identity()
                ));

        // Case 1: If `allTrackers`, update the status entity and delete all existing customizations
        if (Boolean.TRUE.equals(params.getAllTrackers())) {
            status.setAllTrackers(true);
            status.merge();
            em().createQuery("""
                        DELETE FROM StatusApplicability
                        WHERE       status = :status
                        """, StatusApplicability.class)
                    .setParameter("status", status)
                    .executeUpdate();
        }

        // Case 2: If not `allTrackers`, update the status entity (clear the flag) and sync the customizations,
        // inserting new ones and deleting the ones that are no longer applicable
        else {
            status.setAllTrackers(false);
            status.merge();

            // Deleting the ones that are no longer applicable
            for (StatusApplicability customization : customizations) {
                boolean isApplicable = params.getTrackersUid().contains(customization.getTracker().getUid());
                if (!isApplicable) {

                    // Remove the status applicability to the tracker
                    customization.remove();

                    // Remove the field permissions associated to the tracker
                    em().createQuery("""
                                    DELETE FROM FieldPermission
                                    WHERE       status = :status
                                                AND tracker = :tracker
                                    """, FieldPermission.class)
                            .setParameter("status", status)
                            .setParameter("tracker", customization.getTracker())
                            .executeUpdate();
                }
            }

            // Inserting new ones
            for (Long trackerUid : params.getTrackersUid()) {
                if (!customizationMap.containsKey(trackerUid)) {
                    StatusApplicability customization = new StatusApplicability();
                    customization.setStatus(status);
                    customization.setTracker(trackerMap.get(trackerUid));
                    customization.persist();
                }
            }
        }
    }
}