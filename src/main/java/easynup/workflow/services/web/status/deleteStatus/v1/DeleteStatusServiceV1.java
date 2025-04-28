package easynup.workflow.services.web.status.deleteStatus.v1;

import cloudsupport.persistence.BaseEntity;
import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.FieldStatusRule;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusApplicability;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.services.common.AuditingComponent;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;

@Service
public class DeleteStatusServiceV1 extends BaseService {

    @Inject
    private AuditingComponent auditingComponent;

    /**
     * Handles the deletion of a status by performing a soft delete operation.
     * If the status is already marked as deleted, an exception is thrown.
     * The method identifies the status using its unique identifier (UID)
     * and marks it as deleted by setting the deletion timestamp and the user
     * who performed the operation. Additional related records (e.g., transitions
     * or rules) may also require deletion, which is not yet implemented.
     *
     * @param params the parameters containing the UID of the status to be deleted
     */
    @Transactional
    public void handle(DeleteStatusParamsV1 params) {

        // Find
        Status status = findByUid(Status.class, params.getUid())
                    .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Already deleted
        if (status.getDeletedDate() != null)
            throw new BusinessException(STATUS_NOT_FOUND.name());

        // Soft delete
        status.setDeletedDate(OffsetDateTime.now());
        status.setDeletedBy(auditingComponent.getAuditor());
        status.merge();

        // Delete related records
        batchDelete(FieldStatusRule.class, status);
        batchDelete(StatusApplicability.class, status);
        batchDelete(StatusTransition.class, status); // TODO MIGRAR DADOS?
    }

    private void batchDelete(Class<? extends BaseEntity> clazz, Status status) {
        em().createQuery("""
                        DELETE FROM %s WHERE status = :status
                        """.formatted(clazz.getSimpleName()), clazz)
                .setParameter("status", status)
                .executeUpdate();
    }
}