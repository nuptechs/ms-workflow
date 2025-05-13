package easynup.workflow.services.web.field.findFieldApplicability.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.FieldApplicability;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.web.field.findFieldApplicability.v1.embedded.FindFieldApplicabilityCustomizationV1;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.FIELD_NOT_FOUND;

@Service
public class FindFieldApplicabilityServiceV1 extends BaseService {

    /**
     * Handles the process of finding the applicability of a field to various trackers
     * within a specific scope. This includes retrieving the field, its associated trackers,
     * and determining its applicability through customizations.
     *
     * @param params the parameters containing the UID of the field for which
     *               applicability information needs to be retrieved
     * @return a {@code FindFieldApplicabilityReturnV1} object containing information
     *         about the field's details, scope, list of trackers, and their applicability status
     */
    @Transactional(readOnly = true)
    public FindFieldApplicabilityReturnV1 handle(FindFieldApplicabilityParamsV1 params) {

        // Find the field
        Field field = findByUid(Field.class, params.getUid())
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

        // Find customizations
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

        // Match trackers and customizations
        List<FindFieldApplicabilityCustomizationV1> customizationList = new ArrayList<>();
        for (Tracker tracker : trackers) {
            boolean isApplicable = customizationMap.containsKey(tracker.getUid());

            customizationList.add(FindFieldApplicabilityCustomizationV1.builder()
                    .trackerUid(tracker.getUid())
                    .trackerName(tracker.getName())
                    .applicable(isApplicable)
                    .build());
        }
        
        return FindFieldApplicabilityReturnV1.builder()
                .uid(field.getUid())
                .scope(field.getScope())
                .name(field.getName())
                .customizations(customizationList)
                .allTrackers(field.getAllTrackers())
                .build();
    }
}