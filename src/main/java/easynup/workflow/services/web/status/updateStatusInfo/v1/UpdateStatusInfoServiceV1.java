package easynup.workflow.services.web.status.updateStatusInfo.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateStatusInfoServiceV1 extends BaseService {

    /**
     * Handles the update of a status record.
     * This method updates specific attributes of the status, including its name and closed state,
     * based on the provided parameters. Ensures that the name is unique within the specified scope
     * and adheres to defined validation rules.
     *
     * @param params The parameters containing the status UID, optional new name, and optional closed flag.
     *               - The UID identifies the status record to be updated.
     *               - The name, if provided, is standardized, validated for uniqueness within the scope,
     *                 and updated accordingly.
     *               - The closed flag, if provided, updates the finality of the status.
     * @throws BusinessException if the status UID is not found, the provided name is blank,
     *                           or the name is not unique within the same scope.
     */
    @Transactional
    public void handle(UpdateStatusInfoParamsV1 params) {

        // Find
        Status status = findByUid(Status.class, params.getUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Validate
        if (status.getDeletedDate() != null)
            throw new BusinessException(STATUS_NOT_FOUND.name());

        // Update name (optional)
        if (params.getName() != null) {

            // Standardize
            params.setName(params.getName().trim());

            // Must not be blank
            if (StringUtils.isBlank(params.getName()))
                throw new BusinessException(STATUS_NAME_MUST_NOT_BE_BLANK.name());

            // Check if name is unique within the scope
            this.validateNameUniquenessInScope(params.getName(), status.getScope(), status.getUid());

            // Update
            status.setName(params.getName());
        }

        // Update closed flag (optional)
        if (params.getClosed() != null) {
            status.setClosed(params.getClosed());
        }
        
        status.merge();
    }

    /**
     * Validates that the status name is unique within the given scope.
     *
     * @param name The name to validate
     * @param scope The scope in which the name should be unique
     * @param currentUid The UID of the current status (to exclude from uniqueness check)
     * @throws BusinessException if another status with the same name exists in the scope
     */
    private void validateNameUniquenessInScope(String name, String scope, Long currentUid) {

        Long count = em().createQuery("""
                        SELECT COUNT(1)
                        FROM   Status
                        WHERE  name = :name
                               AND scope = :scope
                               AND uid != :currentUid
                               AND deletedDate IS NULL
                        """, Long.class)
                .setParameter("name", name)
                .setParameter("scope", scope)
                .setParameter("currentUid", currentUid)
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(STATUS_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
    }
}