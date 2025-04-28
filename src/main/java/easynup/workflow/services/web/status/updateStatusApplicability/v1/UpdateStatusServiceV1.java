package easynup.workflow.services.web.status.updateStatusApplicability.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateStatusServiceV1 extends BaseService {

    /**
     * Updates the details of an existing status identified by the provided parameters.
     *
     * The method performs the following operations:
     * - Standardizes and trims the status name.
     * - Validates the uniqueness of the status name within the identified scope.
     * - Updates the status name and other optional fields like "closed" and "allTrackers".
     * - Merges the updated status entity into the persistence context.
     *
     * @param params The parameters containing the details for updating the status.
     *               Must include a non-null UID to identify the status and a non-blank name.
     *               Optional fields like "closed" and "allTrackers" can also be provided for update.
     * @throws BusinessException If the status is not found or the provided name is not unique within the scope.
     */
    @Transactional
    public void handle(UpdateStatusParamsV1 params) {

        // Find
        Status status = findByUid(Status.class, params.getUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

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

        // Update allTrackers flag (optional)
        if (params.getAllTrackers() != null) {
            status.setAllTrackers(params.getAllTrackers());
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
                               AND deletedBy IS NULL
                        """, Long.class)
                .setParameter("name", name)
                .setParameter("scope", scope)
                .setParameter("currentUid", currentUid)
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(STATUS_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
    }
}