package easynup.workflow.services.web.role.findRole.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.ROLE_NAME_OR_UID_REQUIRED;
import static easynup.workflow.messages.ServiceError.ROLE_NOT_FOUND;

@Service
public class FindRoleServiceV1 extends BaseService {

    /**
     * Handles the process of fetching a role entity based on the provided search criteria
     * (either UID or name). If the UID is given, it will attempt to find the role by its unique ID.
     * If the name is provided, it will locate the role by its name. Throws a business exception
     * if neither UID nor name is provided or if no role is found matching the input criteria.
     *
     * @param params Input parameters containing either the UID or the name of the role to be fetched.
     *               Must not be null.
     * @return A {@code FindRoleReturnV1} object containing the details of the fetched role,
     *         such as UID, name, imported status, and last import date.
     */
    @Transactional(readOnly = true)
    public FindRoleReturnV1 handle(FindRoleParamsV1 params) {

        // Find
        Role role;
        if (params.getUid() != null) {
            role = findByUid(Role.class, params.getUid())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else if (StringUtils.isNotBlank(params.getName())) {
            role = findByAttr(Role.class, "name", params.getName().trim())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else {
            throw new BusinessException(ROLE_NAME_OR_UID_REQUIRED.name());
        }

        // Validate
        if (role.getDeletedDate() != null)
            throw new BusinessException(ROLE_NOT_FOUND.name());

        return FindRoleReturnV1.builder()
                .uid(role.getUid())
                .name(role.getName())
                .imported(role.getImported())
                .lastImportDate(role.getLastImportDate())
                .build();
    }
}