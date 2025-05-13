package easynup.workflow.services.web.core.describeTrackerState.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.*;
import easynup.workflow.services.common.FieldPermissionComponent;
import easynup.workflow.services.common.StatusTransitionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import easynup.workflow.services.web.core.describeTrackerState.v1.embedded.DescribeTrackerStateFieldV1;
import easynup.workflow.services.web.core.describeTrackerState.v1.embedded.DescribeTrackerStateStatusV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldPermissionV1;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class DescribeTrackerStateServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private FieldPermissionComponent fieldPermissionComponent;
    @Inject
    private StatusTransitionComponent statusTransitionComponent;

    /**
     * Handles the process of describing the tracker state by determining available statuses,
     * fields, and field permissions based on the given parameters.
     *
     * @param params an instance of DescribeTrackerStateParamsV1 containing the tracker UID,
     *               role UID or name, and the current status UID.
     * @return an instance of DescribeTrackerStateReturnV1 detailing the possible next statuses,
     *         default status, available fields, and field permissions applicable for the specified
     *         tracker and role.
     */
    @Transactional(readOnly = true)
    public DescribeTrackerStateReturnV1 handle(DescribeTrackerStateParamsV1 params) {

        // Find
        Tracker tracker = workflowComponent.findRequiredTracker(params.getTrackerUid());
        Role role = workflowComponent.findRequiredRole(params.getRoleUid(), params.getRoleName());
        List<Status> availableStatuses = workflowComponent.findAvailableStatuses(tracker);
        List<Field> availableFields = workflowComponent.findAvailableFields(tracker, role);
        List<FieldPermission> existingFieldPermissions = fieldPermissionComponent.findFieldPermissionsFetchFieldStatus(
                tracker, role, availableStatuses, availableFields);
        List<StatusTransition> existingTransitions = statusTransitionComponent.findTransitionsFetchStatuses(
                tracker, role, availableStatuses);

        // Filter next statuses
        List<Status> nextStatuses = existingTransitions
                .stream()
                .filter(st -> Objects.equals(st.getNextStatus(), params.getCurrentStatusUid()))
                .map(StatusTransition::getNextStatus)
                .collect(Collectors.toList());

        // Filter field permissions for current and next statuses
        List<FieldPermission> fieldPermissions = existingFieldPermissions
                .stream()
                .filter(fp -> nextStatuses.contains(fp.getStatus()) ||
                        Objects.equals(fp.getStatus().getUid(), params.getCurrentStatusUid()))
                .collect(Collectors.toList());

        // Convert
        return DescribeTrackerStateReturnV1.builder()
                .nextStatuses(
                        nextStatuses
                                .stream()
                                .map(s -> DescribeTrackerStateStatusV1.builder()
                                        .uid(s.getUid())
                                        .name(s.getName())
                                        .position(s.getPosition())
                                        .closed(s.getClosed())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .defaultStatus(
                        DescribeTrackerStateStatusV1.builder()
                                .uid(tracker.getDefaultStatus().getUid())
                                .name(tracker.getDefaultStatus().getName())
                                .position(tracker.getDefaultStatus().getPosition())
                                .closed(tracker.getDefaultStatus().getClosed())
                                .build()
                )
                .availableFields(
                        availableFields
                                .stream()
                                .map(f -> DescribeTrackerStateFieldV1.builder()
                                        .uid(f.getUid())
                                        .name(f.getName())
                                        .position(f.getPosition())
                                        .permission(f.getPermission().getId())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .fieldPermissions(
                        fieldPermissions
                                .stream()
                                .map(c -> FindFieldPermissionsFieldPermissionV1.builder()
                                        .statusUid(c.getStatus().getUid())
                                        .fieldUid(c.getField().getUid())
                                        .permission(c.getPermission().getId())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .build();
    }
}
