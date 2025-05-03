package easynup.workflow.services.web.core.findFieldPermissions.v1;

import cloudsupport.services.BaseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FindFieldPermissionsServiceV1 extends BaseService {

    // TODO
    @Transactional
    public FindFieldPermissionsReturnV1 handle(FindFieldPermissionsParamsV1 params) {

        return FindFieldPermissionsReturnV1.builder().build();
    }
}
