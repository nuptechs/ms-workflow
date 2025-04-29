package easynup.workflow.services.web.field.deleteField.v1;

import cloudsupport.persistence.BaseEntity;
import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.FieldApplicability;
import easynup.workflow.persistence.entities.FieldPermission;
import easynup.workflow.persistence.entities.FieldVisibility;
import easynup.workflow.services.common.AuditingComponent;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

import static easynup.workflow.messages.ServiceError.CANNOT_DELETE_BUILTIN_FIELD;
import static easynup.workflow.messages.ServiceError.FIELD_NOT_FOUND;

@Service
public class DeleteFieldServiceV1 extends BaseService {

    @Inject
    private AuditingComponent auditingComponent;

    /**
     * Handles the soft deletion of a field based on its UID. The method checks if the field exists, is not already deleted,
     * and is not a built-in field before performing the deletion. If any of these conditions are not met, it will throw
     * a corresponding exception. The field is marked as deleted by setting the deletion timestamp and the user who performed
     * the deletion. Any associated records to the field (e.g., transitions, rules) should also be removed.
     *
     * @param params the parameters containing the UID of the field to be deleted
     */
    @Transactional
    public void handle(DeleteFieldParamsV1 params) {

        // Find
        Field field = findByUid(Field.class, params.getUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

        // Already deleted
        if (field.getDeletedDate() != null)
            throw new BusinessException(FIELD_NOT_FOUND.name());

        // Deny built in
        if (Boolean.TRUE.equals(field.getBuiltIn()))
            throw new BusinessException(CANNOT_DELETE_BUILTIN_FIELD.name());

        // Soft delete
        field.setDeletedDate(OffsetDateTime.now());
        field.setDeletedBy(auditingComponent.getAuditor());
        field.merge();

        // Delete related records
        batchDelete(FieldApplicability.class, field);
        batchDelete(FieldVisibility.class, field);
        batchDelete(FieldPermission.class, field);
    }

    private void batchDelete(Class<? extends BaseEntity> clazz, Field field) {
        em().createQuery("""
                        DELETE FROM %s WHERE field = :field
                        """.formatted(clazz.getSimpleName()), clazz)
                .setParameter("field", field)
                .executeUpdate();
    }
}