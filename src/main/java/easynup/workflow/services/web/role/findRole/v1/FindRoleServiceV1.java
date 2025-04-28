package easynup.workflow.services.web.role.findRole.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.ROLE_NOT_FOUND;
import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;

@Service
public class FindRoleServiceV1 extends BaseService {

    /**
     * Handles the process of finding a role based on the provided parameters and returns its attributes.
     *
     * @param params the parameters required to find the role, including the UID of the role
     * @return an object containing the details of the found role
     * @throws BusinessException if the role with the specified UID is not found
     */
    @Transactional(readOnly = true)
    public FindRoleReturnV1 handle(FindRoleParamsV1 params) {

        // Find
        Role role = findByUid(Role.class, params.getUid())
                .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));

        return FindRoleReturnV1.builder()
                .uid(role.getUid())
                .name(role.getName())
                .imported(role.getImported())
                .lastImportDate(role.getLastImportDate())
                .build();
    }
}