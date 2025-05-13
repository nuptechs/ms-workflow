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

    /**
     * Creates a new role with the specified parameters and assigns it a unique identifier.
     * The role name must be unique among both imported and locally managed roles.
     *
     * @param params the parameters containing the name of the role to be created.
     *               The role name must not be blank and will be trimmed during processing.
     * @return a {@code Uid} representing the unique identifier of the newly created role.
     * @throws BusinessException if the role name is not unique.
     */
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
                SELECT COUNT(1)
                FROM   Role
                WHERE  name = :name AND deletedDate IS NULL
                """, Long.class)
                .setParameter("name", params.getName())
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(ROLE_NAME_MUST_BE_UNIQUE.name());
    }
}
