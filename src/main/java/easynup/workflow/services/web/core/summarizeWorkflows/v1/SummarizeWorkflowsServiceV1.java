package easynup.workflow.services.web.core.summarizeWorkflows.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.*;
import easynup.workflow.services.common.FieldPermissionComponent;
import easynup.workflow.services.common.StatusTransitionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import easynup.workflow.services.web.core.describeTrackerState.v1.DescribeTrackerStateParamsV1;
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
public class SummarizeWorkflowsServiceV1 extends BaseService {

    // TODO
    @Transactional(readOnly = true)
    public SummarizeWorkflowsReturnV1 handle(DescribeTrackerStateParamsV1 params) {

        return null;
    }
}
