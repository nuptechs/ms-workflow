package easynup.workflow.services.web.core.updateStatusTransitions.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.common.StatusTransitionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import jakarta.inject.Inject;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;

@Service
public class UpdateStatusTransitionsServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private StatusTransitionComponent statusTransitionComponent;

    /**
     * Handles the update of status transitions for a specific tracker and role. This method identifies
     * the necessary changes to be made to the status transitions, including additions and deletions,
     * and updates the database accordingly, ensuring consistency with the provided parameters.
     *
     * @param params the parameters containing the role information (role UID or name),
     *               tracker UID, and the list of desired status transitions.
     */
    @Transactional
    public void handle(UpdateStatusTransitionsParamsV1 params) {

        // Find
        Tracker tracker = workflowComponent.findRequiredTracker(params.getTrackerUid());
        Role role = workflowComponent.findRequiredRole(params.getRoleUid(), params.getRoleName());
        List<Status> availableStatuses = workflowComponent.findAvailableStatuses(tracker);
        List<StatusTransition> existingTransitions = statusTransitionComponent.findExistingTransitions(
                tracker, role, availableStatuses);

        // Map available statuses by UID
        Map<Long, Status> availableStatusesByUid = availableStatuses.stream()
                .collect(Collectors.toMap(
                        Status::getUid,
                        status -> status
                ));

        // Prepares the list of desired transitions
        List<StatusTransition> desiredTransitions = prepareDesiredTransitions(
                params, availableStatusesByUid, role, tracker
        );

        // Filter StatusTransition to be deleted from database
        List<StatusTransition> toBeDeleted = existingTransitions.stream()
                .filter(existing -> desiredTransitions.stream()
                        .noneMatch(desired ->
                                Objects.equals(
                                        existing.getFromStatus() != null ? existing.getFromStatus().getUid() : null,
                                        desired.getFromStatus() != null ? desired.getFromStatus().getUid() : null
                                ) &&
                                        Objects.equals(
                                                existing.getNextStatus().getUid(),
                                                desired.getNextStatus().getUid()
                                        )
                        ))
                .collect(Collectors.toList());

        // StatusTransition to be inserted into to database
        List<StatusTransition> toBeInserted = desiredTransitions.stream()
                .filter(desired -> existingTransitions.stream()
                        .noneMatch(existing ->
                                Objects.equals(
                                        existing.getFromStatus() != null ? existing.getFromStatus().getUid() : null,
                                        desired.getFromStatus() != null ? desired.getFromStatus().getUid() : null
                                ) &&
                                        Objects.equals(
                                                existing.getNextStatus().getUid(),
                                                desired.getNextStatus().getUid()
                                        )
                        ))
                .collect(Collectors.toList());

        // Sync the database
        int count = em().createQuery("""
                        DELETE FROM StatusTransition st
                        WHERE       st IN :transitions
                        """)
                .setParameter("transitions", toBeDeleted)
                .executeUpdate();
        if (count != toBeDeleted.size()) {
            throw new RuntimeException("Unexpected result while deleting transitions. Expected "
                    + toBeDeleted.size() + " but got " + count + ".");
        }
        toBeInserted.forEach(st -> st.persist(false));
    }

    /**
     * Convert the params to JPA entities
     */
    private List<StatusTransition> prepareDesiredTransitions(
            UpdateStatusTransitionsParamsV1 params,
            Map<Long, Status> availableStatusesByUid,
            Role role,
            Tracker tracker) {

        List<StatusTransition> desiredTransitions = new ArrayList<>();
        Set<String> desiredTransitionsProcessed = new HashSet<>();

        if (CollectionUtils.isNotEmpty(params.getAllowedTransitions())) {
            params.getAllowedTransitions().forEach(t -> {
                t.getNextStatusUids().forEach(nextStatusUid -> {

                    // Avoid duplicated transitions (ALREADY DONE BY @Valid)
                    String key = t.getFromStatus() + "->" + nextStatusUid;
                    if (desiredTransitionsProcessed.contains(key))
                        return;

                    // Add the transition
                    StatusTransition st = new StatusTransition();
                    st.setScope(tracker.getScope());
                    st.setRole(role);
                    st.setTracker(tracker);
                    if (t.getFromStatus() != null) { // From may be null
                        st.setFromStatus(availableStatusesByUid.get(t.getFromStatus()));
                        if (st.getFromStatus() == null)
                            throw new BusinessException(STATUS_NOT_FOUND.name());
                    }
                    st.setNextStatus(availableStatusesByUid.get(nextStatusUid));
                    if (st.getNextStatus() == null)
                        throw new BusinessException(STATUS_NOT_FOUND.name());

                    desiredTransitions.add(st);
                    desiredTransitionsProcessed.add(key);
                });
            });
        }
        return desiredTransitions;
    }
}
