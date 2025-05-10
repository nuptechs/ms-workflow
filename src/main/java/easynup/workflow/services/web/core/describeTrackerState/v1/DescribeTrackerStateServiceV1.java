package easynup.workflow.services.web.core.describeTrackerState.v1;

import cloudsupport.services.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DescribeTrackerStateServiceV1 extends BaseService {

    // TODO
    @Transactional(readOnly = true)
    public DescribeTrackerStateReturnV1 handle(DescribeTrackerStateParamsV1 params) {
        return null;
    }
}
