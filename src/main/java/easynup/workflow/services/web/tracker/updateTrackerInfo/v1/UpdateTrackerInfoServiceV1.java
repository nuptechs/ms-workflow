package easynup.workflow.services.web.tracker.updateTrackerInfo.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.Tracker;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateTrackerInfoServiceV1 extends BaseService {

    /**
     * Handles the operation to update a tracker based on the given parameters.
     * It trims and standardizes the provided name, validates name uniqueness within the scope,
     * updates the tracker's name, and optionally updates its default status if specified.
     *
     * @param params The parameters required for updating the tracker. This includes the unique identifier
     *               (UID) of the tracker to update, the new name, and an optional UID of the default status.
     *               The name must be unique within the same scope.
     * @throws BusinessException If the tracker is not found or the name is not unique within the scope.
     */
    @Transactional
    public void handle(UpdateTrackerInfoParamsV1 params) {

        // Find
        Tracker tracker = findByUid(Tracker.class, params.getUid())
                .orElseThrow(() -> new BusinessException(TRACKER_NOT_FOUND.name()));

        // Validate
        if (tracker.getDeletedDate() != null)
            throw new BusinessException(TRACKER_NOT_FOUND.name());

        // Update name (optional)
        if (params.getName() != null) {

            // Standardize
            params.setName(params.getName().trim());

            // Must not be blank
            if (StringUtils.isBlank(params.getName()))
                throw new BusinessException(TRACKER_NAME_MUST_NOT_BE_BLANK.name());

            // Check if name is unique within the scope
            this.validateNameUniquenessInScope(params.getName(), tracker.getScope(), tracker.getUid());

            // Update
            tracker.setName(params.getName());
        }

        // Update default status (optional)
        if (params.getDefaultStatusUid() != null) {

            // Find status
            Status defaultStatus = findByUid(Status.class, params.getDefaultStatusUid())
                    .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

            tracker.setDefaultStatus(defaultStatus);
        }

        tracker.merge();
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
                        FROM   Tracker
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
            throw new BusinessException(TRACKER_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
    }
}