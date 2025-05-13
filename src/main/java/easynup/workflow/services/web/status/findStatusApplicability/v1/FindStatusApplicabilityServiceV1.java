package easynup.workflow.services.web.status.findStatusApplicability.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusApplicability;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.web.status.findStatusApplicability.v1.embedded.FindStatusApplicabilityCustomizationV1;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;

@Service
public class FindStatusApplicabilityServiceV1 extends BaseService {

    /**
     * Handles the process of determining the applicability of a status to trackers within a specific scope.
     * This method retrieves the status based on the provided UID, identifies trackers within the corresponding scope,
     * and evaluates whether the status applies to each tracker. The result includes a breakdown of the customizations
     * and the overall status applicability details.
     *
     * @param params The parameters for finding status applicability, which include the UID of the status.
     * @return A {@link FindStatusApplicabilityReturnV1} object containing details about the status, its scope,
     *         name, whether it applies to all trackers, and a detailed list of customizations showing applicability
     *         to individual trackers.
     */
    @Transactional(readOnly = true)
    public FindStatusApplicabilityReturnV1 handle(FindStatusApplicabilityParamsV1 params) {

        // Find the status
        Status status = findByUid(Status.class, params.getUid())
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

        // Find customizations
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

        // Match trackers and customizations
        List<FindStatusApplicabilityCustomizationV1> customizationList = new ArrayList<>();
        for (Tracker tracker : trackers) {
            boolean isApplicable = customizationMap.containsKey(tracker.getUid());

            customizationList.add(FindStatusApplicabilityCustomizationV1.builder()
                    .trackerUid(tracker.getUid())
                    .trackerName(tracker.getName())
                    .applicable(isApplicable)
                    .build());
        }
        
        return FindStatusApplicabilityReturnV1.builder()
                .uid(status.getUid())
                .scope(status.getScope())
                .name(status.getName())
                .customizations(customizationList)
                .allTrackers(status.getAllTrackers())
                .build();
    }
}