package easynup.workflow.services.web.status.createStatus.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.Uid;
import cloudsupport.services.UidGenerator;
import easynup.workflow.persistence.entities.Status;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import static easynup.workflow.messages.ServiceError.STATUS_NAME_MUST_BE_UNIQUE_IN_SCOPE;

@Service
public class CreateStatusServiceV1 extends BaseService {

    /**
     * Handles the creation of a new status within a specified scope. The method standardizes
     * the input parameters, validates the uniqueness of the status name within the given scope,
     * determines the next position for the status, and persists it in the database.
     *
     * @param params the parameters required to create the new status. Includes scope, name,
     *               and whether it is a closed state. The scope serves as a tenant discriminator,
     *               and the name must be unique within its scope.
     * @return the unique identifier (Uid) of the newly created status.
     * @throws BusinessException if a status with same name already exists in the scope
     */
    @Transactional
    public Uid handle(CreateStatusParamsV1 params) {

        // Standardize
        params.setScope(params.getScope().trim());
        params.setName(params.getName().trim());

        // Check params
        this.validate(params);

        // Determine next position within the same scope
        Integer maxPosition = em().createQuery("""
                                SELECT MAX(position) 
                                FROM   Status
                                WHERE  scope = :scope AND deletedDate IS NULL
                                """,
                        Integer.class)
                .setParameter("scope", params.getScope())
                .getSingleResult();
        int nextPosition = (maxPosition == null ? 0 : maxPosition) + 1;

        // Persist new status
        Status e = new Status();
        e.setUid(UidGenerator.nextLong());
        e.setScope(params.getScope());
        e.setName(params.getName());
        e.setPosition(nextPosition);
        e.setClosed(Boolean.TRUE.equals(params.getClosed()));
        e.setAllTrackers(false);
        e.persist();

        return new Uid(e.getUid());
    }

    private void validate(CreateStatusParamsV1 params) {

        // Name must be unique within a scope
        Long count = em().createQuery("""
                        SELECT COUNT(1)
                        FROM   Status
                        WHERE  scope = :scope AND name = :name AND deletedDate IS NULL
                        """, Long.class)
                .setParameter("scope", params.getScope())
                .setParameter("name", params.getName())
                .getSingleResult();

        if (count > 0) {
            throw new BusinessException(STATUS_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
        }
    }
}