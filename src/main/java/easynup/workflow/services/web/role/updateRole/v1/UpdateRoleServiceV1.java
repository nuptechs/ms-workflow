package easynup.workflow.services.web.role.updateRole.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateRoleServiceV1 extends BaseService {

    /**
     * Updates a role entity based on the provided parameters. The role can be identified
     * by its unique identifier (UID) or its current name. Updates are only allowed for
     * roles that are locally managed and not imported from an external source. If a new
     * name is provided, it must not be blank and must be unique among all roles.
     *
     * @param params The parameters containing the role identification details
     *               (UID or current name) and the new name for the role, if applicable.
     *               - `currentName` is the current name of the role to be updated.
     *               - `uid` is the unique identifier of the role to be updated.
     *               - `newName` is the new name of the role, which must be unique and non-blank.
     * @throws BusinessException if neither UID nor current name is provided, if the role
     *                            cannot be found, if the role is imported, if the new name
     *                            is blank, or if the new name is not unique.
     */
    @Transactional
    public void handle(UpdateRoleParamsV1 params) {

        // Find
        Role role;
        if (params.getUid() != null) {
            role = findByUid(Role.class, params.getUid())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else if (StringUtils.isNotBlank(params.getCurrentName())) {
            role = findByAttr(Role.class, "name", params.getCurrentName().trim())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else {
            throw new BusinessException(ROLE_NAME_OR_UID_REQUIRED.name());
        }

        // Validate
        if (role.getDeletedDate() != null)
            throw new BusinessException(ROLE_NOT_FOUND.name());

        // Deny if not managed by this service
        if (Boolean.TRUE.equals(role.getImported()))
            throw new BusinessException(CANNOT_MODIFY_IMPORTED_ROLE.name());

        // Update name (optional)
        if (params.getNewName() != null) {

            // Standardize
            params.setNewName(params.getNewName().trim());

            // Must not be blank
            if (StringUtils.isBlank(params.getNewName()))
                throw new BusinessException(ROLE_NAME_MUST_NOT_BE_BLANK.name());

            // Check if name is unique
            this.validateNameUniqueness(params.getNewName(), role.getUid());

            // Update
            role.setName(params.getNewName());
        }

        role.merge();
    }

    /**
     * Validates that the role name is unique.
     *
     * @param name The name to validate
     * @param currentUid The UID of the current role (to exclude from uniqueness check)
     * @throws BusinessException if another role with the same name exists
     */
    private void validateNameUniqueness(String name, Long currentUid) {

        Long count = em().createQuery("""
                        SELECT COUNT(1)
                        FROM   Role
                        WHERE  name = :name
                               AND uid != :currentUid
                               AND deletedDate IS NULL
                        """, Long.class)
                .setParameter("name", name)
                .setParameter("currentUid", currentUid)
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(ROLE_NAME_MUST_BE_UNIQUE.name());
    }
}
