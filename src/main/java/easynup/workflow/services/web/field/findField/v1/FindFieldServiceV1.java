package easynup.workflow.services.web.field.findField.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.FIELD_NOT_FOUND;

@Service
public class FindFieldServiceV1 extends BaseService {

    /**
     * Handles the retrieval of a specific field based on the provided parameters.
     * This method fetches the field entity by its UID and transforms it into a data transfer object (DTO)
     * containing relevant field details.
     *
     * @param params the parameters containing the UID of the field to retrieve
     * @return a DTO containing the details of the specific field
     * @throws BusinessException if the field with the specified UID does not exist
     */
    @Transactional(readOnly = true)
    public FindFieldReturnV1 handle(FindFieldParamsV1 params) {

        // Find
        Field field = findByUid(Field.class, params.getUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

        // Validate
        if (field.getDeletedDate() != null)
            throw new BusinessException(FIELD_NOT_FOUND.name());

        return FindFieldReturnV1.builder()
                .uid(field.getUid())
                .scope(field.getScope())
                .name(field.getName())
                .position(field.getPosition())
                // TODO voltar modo redmine?
                //.required(field.getRequired())
                .permission(field.getPermission().getId())
                .filter(field.getFilter())
                .searchable(field.getSearchable())
                .allRoles(field.getAllRoles())
                .allTrackers(field.getAllTrackers())
                .format(field.getFormat())
                .description(field.getDescription())
                .builtIn(field.getBuiltIn())
                .build();
    }
}