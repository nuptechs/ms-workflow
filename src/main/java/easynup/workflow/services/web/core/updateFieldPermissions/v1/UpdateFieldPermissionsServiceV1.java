package easynup.workflow.services.web.core.updateFieldPermissions.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.common.FieldPermissionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateFieldPermissionsServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private FieldPermissionComponent fieldPermissionComponent;

    // TODO
    @Transactional
    public void handle(UpdateFieldPermissionsParamsV1 params) {

        // Find
        Tracker tracker = workflowComponent.findRequiredTracker(params.getTrackerUid());
        Role role = workflowComponent.findRequiredRole(params.getRoleUid(), params.getRoleName());

    }
}
