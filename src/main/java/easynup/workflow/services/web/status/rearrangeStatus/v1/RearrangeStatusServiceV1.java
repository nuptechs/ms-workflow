package easynup.workflow.services.web.status.rearrangeStatus.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class RearrangeStatusServiceV1 extends BaseService {

    @Transactional
    public void handle(RearrangeStatusParamsV1 params) {

        // Standardize
        params.setNameAfter(params.getNameAfter().trim());

        // Check params
        this.validate(params);

        // Find
        Role role = findByUid(Role.class, params.getUid())
                .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));

        // Deny if not managed by this service
        if (Boolean.TRUE.equals(role.getImported()))
            throw new BusinessException(CANNOT_MODIFY_IMPORTED_ROLE.name());

        // Update
        role.setName(params.getNameAfter());
        role.merge();
    }

    private void validate(RearrangeStatusParamsV1 params) {

        // Name must be unique
        Long count = em().createQuery("""
                SELECT COUNT(1) FROM Role WHERE name = :name AND deletedBy IS NULL""", Long.class) // JPQL
                .setParameter("name", params.getNameAfter())
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(ROLE_NAME_MUST_BE_UNIQUE.name());
    }
}
