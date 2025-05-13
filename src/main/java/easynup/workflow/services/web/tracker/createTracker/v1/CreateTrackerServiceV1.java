package easynup.workflow.services.web.tracker.createTracker.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.Uid;
import cloudsupport.services.UidGenerator;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.Tracker;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;
import static easynup.workflow.messages.ServiceError.TRACKER_NAME_MUST_BE_UNIQUE_IN_SCOPE;

@Service
public class CreateTrackerServiceV1 extends BaseService {

    /**
     * Handles the creation of a new tracker within a specified scope.
     * This method standardizes the input parameters, validates their uniqueness,
     * determines the next position for the tracker within the scope,
     * and persists the newly created tracker entity.
     *
     * @param params Parameters for creating a new tracker, including the scope,
     *               name, and default status UID. The name must be unique within
     *               the specified scope.
     * @return A unique identifier (Uid) representing the newly created tracker.
     * @throws BusinessException If the status specified by the defaultStatusUid
     *                           does not exist or if the specified tracker name
     *                           is not unique within the given scope.
     */
    @Transactional
    public Uid handle(CreateTrackerParamsV1 params) {

        // Standardize
        params.setScope(params.getScope().trim());
        params.setName(params.getName().trim());

        // Check params
        this.validate(params);

        // Determine next position within the same scope
        Integer maxPosition = em().createQuery("""
                                SELECT MAX(position) 
                                FROM   Tracker
                                WHERE  scope = :scope AND deletedDate IS NULL
                                """,
                        Integer.class)
                .setParameter("scope", params.getScope())
                .getSingleResult();
        int nextPosition = (maxPosition == null ? 0 : maxPosition) + 1;

        // Find status
        Status defaultStatus = findByUid(Status.class, params.getDefaultStatusUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Persist new tracker
        Tracker e = new Tracker();
        e.setUid(UidGenerator.nextLong());
        e.setScope(params.getScope());
        e.setName(params.getName());
        e.setPosition(nextPosition);
        e.setDefaultStatus(defaultStatus);
        e.persist();

        return new Uid(e.getUid());
    }

    private void validate(CreateTrackerParamsV1 params) {

        // Name must be unique within a scope
        Long count = em().createQuery("""
                        SELECT COUNT(1)
                        FROM   Tracker
                        WHERE  scope = :scope AND name = :name AND deletedDate IS NULL
                        """, Long.class)
                .setParameter("scope", params.getScope())
                .setParameter("name", params.getName())
                .getSingleResult();

        if (count > 0) {
            throw new BusinessException(TRACKER_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
        }
    }
}