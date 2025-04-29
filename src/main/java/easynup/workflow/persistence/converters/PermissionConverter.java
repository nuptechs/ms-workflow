package easynup.workflow.persistence.converters;

import cloudsupport.persistence.UnexpectedEnumValueException;
import easynup.workflow.persistence.entities.Permission;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PermissionConverter implements AttributeConverter<Permission, String> {

    @Override
    public String convertToDatabaseColumn(Permission valor) {
        return valor == null ? null : valor.getId();
    }

    @Override
    public Permission convertToEntityAttribute(String id) {
        return (id == null) ? null : Permission.getEnum(id)
                .orElseThrow(() -> new UnexpectedEnumValueException(id));
    }
}