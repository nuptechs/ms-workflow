package easynup.workflow.services.web.field.updateField.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateFieldServiceV1 extends BaseService {

    @Transactional
    public void handle(UpdateFieldParamsV1 params) {

        // Find
        Field field = findByUid(Field.class, params.getUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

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
        
        // Update required flag (optional)
        if (params.getRequired() != null) {
            field.setRequired(params.getRequired());
        }
        
        // Update filter flag (optional)
        if (params.getFilter() != null) {
            field.setFilter(params.getFilter());
        }
        
        // Update searchable flag (optional)
        if (params.getSearchable() != null) {
            field.setSearchable(params.getSearchable());
        }
        
        // Update allRoles flag (optional)
        if (params.getAllRoles() != null) {
            field.setAllRoles(params.getAllRoles());
        }
        
        // Update allTrackers flag (optional)
        if (params.getAllTrackers() != null) {
            field.setAllTrackers(params.getAllTrackers());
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
                               AND deletedBy IS NULL
                        """, Long.class)
                .setParameter("name", name)
                .setParameter("scope", scope)
                .setParameter("currentUid", currentUid)
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(FIELD_NAME_MUST_BE_UNIQUE_IN_SCOPE.name());
    }
}