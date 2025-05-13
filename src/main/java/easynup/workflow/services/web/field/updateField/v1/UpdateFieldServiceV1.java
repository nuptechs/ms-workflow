package easynup.workflow.services.web.field.updateField.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.Permission;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateFieldServiceV1 extends BaseService {

    /**
     * Handles the update of a field based on the provided parameters.
     *
     * @param params The object containing the details for updating the field, including:
     *               - uid: The UID of the field to update (required).
     *               - name: The new name of the field, if applicable. It must be unique within the scope.
     *               - required: The flag indicating if the field is required (optional).
     *               - filter: The flag indicating if the field can be used as a search filter (optional).
     *               - searchable: The flag indicating if the field is searchable (optional).
     *               - format: The format specification for the field (optional).
     *               - description: A description for the field (optional).
     * @throws BusinessException if the field with the specified UID is not found,
     *                           if attempting to modify a built-in field,
     *                           if the field name is blank or not unique within the scope,
     *                           or for other validation errors.
     */
    @Transactional
    public void handle(UpdateFieldParamsV1 params) {

        // Find
        Field field = findByUid(Field.class, params.getUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

        // Validate
        if (field.getDeletedDate() != null)
            throw new BusinessException(FIELD_NOT_FOUND.name());

        // Update name (optional)
        if (params.getName() != null) {

            // Deny built in
            if (Boolean.TRUE.equals(field.getBuiltIn()))
                throw new BusinessException(CANNOT_NAME_OF_BUILTIN_FIELD.name());

            // Standardize
            params.setName(params.getName().trim());

            // Must not be blank
            if (StringUtils.isBlank(params.getName()))
                throw new BusinessException(FIELD_NAME_MUST_NOT_BE_BLANK.name());

            // Check if name is unique within the scope
            this.validateNameUniquenessInScope(params.getName(), field.getScope(), field.getUid());

            // Update
            field.setName(params.getName());
        }
        
        // Update permission (optional)
        if (params.getPermission() != null) {
            field.setPermission(Permission.getEnum(params.getPermission())
                    .orElseThrow(() -> new BusinessException(PERMISSION_NOT_FOUND.name())));

            // TODO voltar modo redmine?
            // field.setRequired(params.getRequired());

            // TODO sync FieldPermissions se modo redmine
        }
        
        // Update filter flag (optional)
        if (params.getFilter() != null) {
            field.setFilter(params.getFilter());
        }
        
        // Update searchable flag (optional)
        if (params.getSearchable() != null) {
            field.setSearchable(params.getSearchable());
        }

        // Update format (optional)
        if (params.getFormat() != null) {

            // Deny built in
            if (Boolean.TRUE.equals(field.getBuiltIn()))
                throw new BusinessException(CANNOT_FORMAT_OF_BUILTIN_FIELD.name());

            field.setFormat(params.getFormat().trim());
        }
        
        // Update description (optional)
        if (params.getDescription() != null) {
            field.setDescription(params.getDescription().trim());
        }
        
        field.merge();
    }

    /**
     * Validates that the field name is unique within the given scope.
     *
     * @param name The name to validate
     * @param scope The scope in which the name should be unique
     * @param currentUid The UID of the current field (to exclude from uniqueness check)
     * @throws BusinessException if another field with the same name exists in the scope
     */
    private void validateNameUniquenessInScope(String name, String scope, Long currentUid) {

        Long count = em().createQuery("""
                        SELECT COUNT(1)
                        FROM   Field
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
            throw new BusinessException(FIELD_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
    }
}