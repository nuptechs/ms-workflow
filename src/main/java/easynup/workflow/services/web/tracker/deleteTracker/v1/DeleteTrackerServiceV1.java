package easynup.workflow.services.web.tracker.deleteTracker.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.common.AuditingComponent;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

import static easynup.workflow.messages.ServiceError.TRACKER_NOT_FOUND;

@Service
public class DeleteTrackerServiceV1 extends BaseService {

    @Inject
    private AuditingComponent auditingComponent;

    /**
     * Handles the deletion of a tracker by performing a soft delete.
     * The tracker identified by the UID is marked as deleted, and the deletion is
     * timestamped and attributed to the current auditor.
     *
     * @param params the parameters containing the UID of the tracker to be deleted
     *               for the soft-deletion operation
     * @throws BusinessException if the tracker is not found or if the tracker
     *                           has already been deleted
     */
    @Transactional
    public void handle(DeleteTrackerParamsV1 params) {

        // Find
        Tracker tracker = findByUid(Tracker.class, params.getUid())
                .orElseThrow(() -> new BusinessException(TRACKER_NOT_FOUND.name()));

        // Already deleted
        if (tracker.getDeletedDate() != null)
            throw new BusinessException(TRACKER_NOT_FOUND.name());

        // Soft delete
        tracker.setDeletedDate(OffsetDateTime.now());
        tracker.setDeletedBy(auditingComponent.getAuditor());
        tracker.merge();

        // TODO: Delete related records (transitions, rules, etc. that use this status)
    }
}