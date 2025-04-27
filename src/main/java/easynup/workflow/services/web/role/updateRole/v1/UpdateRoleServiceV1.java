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
     * Updates the name of a locally managed role identified by its unique identifier (UID).
     * The new role name must be unique among both imported and locally created roles.
     * Note that roles marked as imported cannot be updated.
     *
     * @param params An object containing the details of the role to be updated,
     *               including the UID of the role and the desired new name.
     *               - The `uid` represents the unique identifier of the role.
     *               - The `nameAfter` represents the new name to assign to the role.
     *               The `nameAfter` is trimmed for standardization.
     *               If the role with the specified UID is not found,
     *               or the new name is not unique, or the role is imported,
     *               appropriate exceptions are thrown.
     */
    @Transactional
    public void handle(UpdateRoleParamsV1 params) {

        // Find
        Role role = findByUid(Role.class, params.getUid())
                .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));

        // Deny if not managed by this service
        if (Boolean.TRUE.equals(role.getImported()))
            throw new BusinessException(CANNOT_MODIFY_IMPORTED_ROLE.name());

        // Update name (optional)
        if (params.getName() != null) {

            // Standardize
            params.setName(params.getName().trim());

            // Must not be blank
            if (StringUtils.isBlank(params.getName()))
                throw new BusinessException(ROLE_NAME_MUST_NOT_BE_BLANK.name());

            // Check if name is unique
            this.validateNameUniqueness(params.getName(), role.getUid());

            // Update
            role.setName(params.getName());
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
                               AND deletedBy IS NULL
                        """, Long.class)
                .setParameter("name", name)
                .setParameter("currentUid", currentUid)
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(ROLE_NAME_MUST_BE_UNIQUE.name());
    }
}
