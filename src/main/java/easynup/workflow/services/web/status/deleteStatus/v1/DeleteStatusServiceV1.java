package easynup.workflow.services.web.status.deleteStatus.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.services.common.AuditingComponent;
import jakarta.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

import static easynup.workflow.messages.ServiceError.ROLE_NAME_OR_UID_REQUIRED;
import static easynup.workflow.messages.ServiceError.ROLE_NOT_FOUND;

@Service
public class DeleteStatusServiceV1 extends BaseService {

    @Inject
    private AuditingComponent auditingComponent;

    @Transactional
    public void handle(DeleteStatusParamsV1 params) {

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

        // Sync
        // TODO apagar relacoes
    }
}
