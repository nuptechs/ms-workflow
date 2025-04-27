package easynup.workflow.services.web.status.createStatus.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.Uid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateStatusServiceV1 extends BaseService {

    @Transactional
    public Uid handle(CreateStatusParamsV1 params) {

        return null;
    }

    private void validate(CreateStatusParamsV1 params) {

    }
}
