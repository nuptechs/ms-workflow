package easynup.workflow.services.web.core.copyWorkflow.v1;

import cloudsupport.services.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CopyWorkflowServiceV1 extends BaseService {

    // TODO
    @Transactional(readOnly = true)
    public void handle(CopyWorkflowParamsV1 params) {

    }
}
