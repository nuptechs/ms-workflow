package easynup.workflow.services.web.core.findFieldPermissions.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.*;
import easynup.workflow.services.common.FieldPermissionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldPermissionV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsFieldV1;
import easynup.workflow.services.web.core.findFieldPermissions.v1.embedded.FindFieldPermissionsStatusV1;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FindFieldPermissionsServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private FieldPermissionComponent fieldPermissionComponent;

    @Transactional(readOnly = true)
    public FindFieldPermissionsReturnV1 handle(FindFieldPermissionsParamsV1 params) {

        // Find
        Tracker tracker = workflowComponent.findRequiredTracker(params.getTrackerUid());
        Role role = workflowComponent.findRequiredRole(params.getRoleUid(), params.getRoleName());
        List<Status> availableStatuses = workflowComponent.findAvailableStatuses(tracker);
        List<Field> availableFields = workflowComponent.findAvailableFields(tracker, role);
        List<FieldPermission> existingCustomizations = fieldPermissionComponent.findExistingCustomizations(
                tracker, role, availableStatuses, availableFields);

        // Convert
        return FindFieldPermissionsReturnV1.builder()
                .scope(tracker.getScope())
                .trackerUid(tracker.getUid())
                .roleUid(role.getUid())
                .availableStatuses(
                        availableStatuses
                                .stream()
                                .map(s -> FindFieldPermissionsStatusV1.builder()
                                        .uid(s.getUid())
                                        .name(s.getName())
                                        .position(s.getPosition())
                                        .closed(s.getClosed())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .availableFields(
                        availableFields
                                .stream()
                                .map(f -> FindFieldPermissionsFieldV1.builder()
                                        .uid(f.getUid())
                                        .name(f.getName())
                                        .position(f.getPosition())
                                        .permission(f.getPermission().getId())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .customizations(
                        existingCustomizations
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
