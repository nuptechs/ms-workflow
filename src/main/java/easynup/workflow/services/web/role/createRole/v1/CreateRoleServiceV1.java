package easynup.workflow.services.web.role.createRole.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.Uid;
import cloudsupport.services.UidGenerator;
import easynup.workflow.persistence.entities.Role;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.ROLE_NAME_MUST_BE_UNIQUE;

@Service
public class CreateRoleServiceV1 extends BaseService {

    @Transactional
    public Uid handle(CreateRoleParamsV1 params) {

        // Standardize
        params.setName(params.getName().trim());

        // Check params
        this.validate(params);

        // Save
        Role e = new Role();
        e.setUid(UidGenerator.nextLong());
        e.setName(params.getName());
        e.setImported(false);
        e.persist();

        return new Uid(e.getUid());
    }

    private void validate(CreateRoleParamsV1 params) {

        // Name must be unique
        Long count = em().createQuery("""
                SELECT COUNT(1) FROM Role WHERE name = :name AND deletedBy IS NULL """, Long.class) // JPQL
                .setParameter("name", params.getName())
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(ROLE_NAME_MUST_BE_UNIQUE.name());
    }
}
