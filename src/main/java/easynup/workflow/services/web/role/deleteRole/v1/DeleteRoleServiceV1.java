package easynup.workflow.services.web.role.deleteRole.v1;

import cloudsupport.persistence.BaseEntity;
import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.FieldStatusRule;
import easynup.workflow.persistence.entities.FieldVisibility;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.services.common.AuditingComponent;
import jakarta.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

import static easynup.workflow.messages.ServiceError.ROLE_NAME_OR_UID_REQUIRED;
import static easynup.workflow.messages.ServiceError.ROLE_NOT_FOUND;

@Service
public class DeleteRoleServiceV1 extends BaseService {

    @Inject
    private AuditingComponent auditingComponent;

    /**
     * Handles the deletion of a role. The deletion is performed as a "soft delete",
     * by updating the deleted date and deleted by fields for the specified role.
     * The role can be identified either by its unique identifier (UID) or its name.
     * Throws a {@link BusinessException} if the role is not found or if mandatory parameters are missing.
     *
     * @param params The parameters containing the necessary information to identify
     *               the role to be deleted. Either the UID or the name must be provided.
     */
    @Transactional
    public void handle(DeleteRoleParamsV1 params) {

        // Find
        Role role;
        if (params.getUid() != null) {
            role = findByUid(Role.class, params.getUid())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else if (StringUtils.isNotBlank(params.getName())) {
            role = findByAttr(Role.class, "name", params.getName().trim())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else {
            throw new BusinessException(ROLE_NAME_OR_UID_REQUIRED.name());
        }

        // Already deleted
        if (role.getDeletedDate() != null)
            throw new BusinessException(ROLE_NOT_FOUND.name());

        // Soft delete
        role.setDeletedDate(OffsetDateTime.now());
        role.setDeletedBy(auditingComponent.getAuditor());
        role.merge();

        // Delete related records
        batchDelete(FieldVisibility.class, role);
        batchDelete(FieldStatusRule.class, role);
        batchDelete(StatusTransition.class, role); // TODO MIGRAR DADOS?
    }

    private void batchDelete(Class<? extends BaseEntity> clazz, Role role) {
        em().createQuery("""
                        DELETE FROM %s WHERE role = :role
                        """.formatted(clazz.getSimpleName()), clazz)
                .setParameter("role", role)
                .executeUpdate();
    }
}
