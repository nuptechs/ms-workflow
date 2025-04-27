package easynup.workflow.services.web.status.updateStatus.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.STATUS_NAME_MUST_BE_UNIQUE_IN_SCOPE;
import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;

@Service
public class UpdateStatusServiceV1 extends BaseService {

    /**
     * Updates an existing status identified by its unique identifier (UID).
     * The status name must be unique within the same scope.
     * 
     * @param params An object containing the details of the status to be updated,
     *               including the UID of the status and the new values to assign.
     *               - The `uid` represents the unique identifier of the status.
     *               - The `name` represents the new name to assign to the status.
     *               - The `closed` indicates whether this status is final.
     *               - The `allTrackers` indicates whether this status applies to all trackers.
     *               All string values are trimmed for standardization.
     *               If the status with the specified UID is not found,
     *               or the new name is not unique within the scope,
     *               appropriate exceptions are thrown.
     */
    @Transactional
    public void handle(UpdateStatusParamsV1 params) {

        // Standardize
        params.setName(params.getName().trim());

        // Find
        Status status = findByUid(Status.class, params.getUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Check if name is unique within the scope
        this.validateNameUniquenessInScope(params.getName(), status.getScope(), status.getUid());

        // Update
        status.setName(params.getName());
        
        // Update optional fields if they are provided
        if (params.getClosed() != null) {
            status.setClosed(params.getClosed());
        }
        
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