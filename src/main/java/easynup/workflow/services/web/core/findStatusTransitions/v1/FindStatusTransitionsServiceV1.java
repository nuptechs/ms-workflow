package easynup.workflow.services.web.core.findStatusTransitions.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.common.StatusTransitionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsStatusV1;
import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsTransitionsV1;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FindStatusTransitionsServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private StatusTransitionComponent statusTransitionComponent;

    /**
     * Handles the finding of status transitions for a given role and tracker.
     * Retrieves the available statuses applicable to the tracker and maps allowed
     * status transitions based on existing configurations.
     *
     * @param params The parameters containing the role UID, role name (optional),
     * and tracker UID to identify the scope, role, and tracker details.
     * @return A {@code FindStatusTransitionsReturnV1} object containing the scope,
     * tracker UID, role UID, list of available statuses, and allowed transitions
     * for the specified role and tracker.
     */
    @Transactional(readOnly = true)
    public FindStatusTransitionsReturnV1 handle(FindStatusTransitionsParamsV1 params) {

        // Find
        Tracker tracker = workflowComponent.findRequiredTracker(params.getTrackerUid());
        Role role = workflowComponent.findRequiredRole(params.getRoleUid(), params.getRoleName());
        List<Status> availableStatuses = workflowComponent.findAvailableStatuses(tracker);
        List<StatusTransition> existingTransitions = statusTransitionComponent.findExistingTransitions(
                tracker, role, availableStatuses);

        // Map existing transitions by fromStatus
        Map<Long, List<Long>> existingTransitionsByFromStatus =
                existingTransitions.stream().collect(
                        Collectors.groupingBy(
                                t -> t.getFromStatus().getUid(),
                                Collectors.mapping(t -> t.getNextStatus().getUid(), Collectors.toList())));

        // Convert
        return FindStatusTransitionsReturnV1.builder()
                .scope(tracker.getScope())
                .trackerUid(tracker.getUid())
                .roleUid(role.getUid())
                .availableStatuses(
                        availableStatuses
                                .stream()
                                .map(s -> FindStatusTransitionsStatusV1.builder()
                                        .uid(s.getUid())
                                        .name(s.getName())
                                        .position(s.getPosition())
                                        .closed(s.getClosed())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .allowedTransitions(
                        existingTransitionsByFromStatus
                                .entrySet()
                                .stream()
                                .map(t -> FindStatusTransitionsTransitionsV1.builder()
                                        .fromStatus(t.getKey())
                                        .nextStatusUids(t.getValue())
                                        .build()
                                )
                                .collect(Collectors.toUnmodifiableList())
                )
                .build();
    }
}
