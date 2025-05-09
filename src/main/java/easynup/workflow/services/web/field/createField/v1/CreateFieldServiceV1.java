package easynup.workflow.services.web.field.createField.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.Uid;
import cloudsupport.services.UidGenerator;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.Permission;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import static easynup.workflow.messages.ServiceError.FIELD_NAME_MUST_BE_UNIQUE_IN_SCOPE;
import static easynup.workflow.messages.ServiceError.PERMISSION_NOT_FOUND;

@Service
public class CreateFieldServiceV1 extends BaseService {

    /**
     * Handles the creation of a new field within a specific scope. The method validates the input,
     * determines the next available position within the specified scope, and persists the field information.
     *
     * @param params the parameters required to create a new field. It includes:
     *               - scope: the scope of the new field, serving as a tenant discriminator.
     *               - name: the name of the new field, which must be unique within its scope.
     *               - required: indicates if the field is mandatory.
     *               - filter: denotes if the field can be used as a filter in searches.
     *               - searchable: specifies if the field is searchable (can be indexed).
     *               - format: format specification for the field (e.g., date or number format).
     *               - description: a description of the field.
     * @return a {@link Uid} object representing the unique identifier of the newly created field.
     */
    @Transactional
    public Uid handle(@Valid CreateFieldParamsV1 params) {

        // Standardize
        params.setScope(params.getScope().trim());
        params.setName(params.getName().trim());
        if (params.getFormat() != null) {
            params.setFormat(params.getFormat().trim());
        }
        if (params.getDescription() != null) {
            params.setDescription(params.getDescription().trim());
        }

        // Check params
        this.validate(params);

        // Permission param
        Permission permission = Permission.EDITABLE;
        if (params.getPermission() != null) {
            permission = Permission.getEnum(params.getPermission())
                    .orElseThrow(() -> new BusinessException(PERMISSION_NOT_FOUND.name()));
        }

        // Determine next position within the same scope
        Integer maxPosition = em().createQuery("""
                                SELECT MAX(position) 
                                FROM   Field
                                WHERE  scope = :scope 
                                       AND deletedBy IS NULL
                                       AND builtIn IS FALSE
                                       """,
                        Integer.class)
                .setParameter("scope", params.getScope())
                .getSingleResult();
        int nextPosition = (maxPosition == null ? 0 : maxPosition) + 1;

        // Persist new field
        Field e = new Field();
        e.setUid(UidGenerator.nextLong());
        e.setScope(params.getScope());
        e.setName(params.getName());
        e.setFormat(params.getFormat());
        e.setDescription(params.getDescription());
        e.setPosition(nextPosition);
        e.setBuiltIn(false);

        // TODO voltar modo redmine?
        // e.setRequired(params.getRequired() != null ? params.getRequired() : false);

        e.setPermission(permission);
        e.setFilter(params.getFilter() != null ? params.getFilter() : false);
        e.setSearchable(params.getSearchable() != null ? params.getSearchable() : false);
        e.setAllRoles(false);
        e.setAllTrackers(false);
        e.persist();

        return new Uid(e.getUid());
    }

    private void validate(CreateFieldParamsV1 params) {

        // Name must be unique within a scope
        Long count = em().createQuery("""
                        SELECT COUNT(1)
                        FROM   Field
                        WHERE  scope = :scope AND name = :name AND deletedBy IS NULL
                        """, Long.class)
                .setParameter("scope", params.getScope())
                .setParameter("name", params.getName())
                .getSingleResult();

        if (count > 0) {
            throw new BusinessException(FIELD_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
        }
    }
}