package dominio.arquetipo.persistence.converters.job;

import cloudsupport.services.jobs.ExecutionStatus;
import cloudsupport.persistence.UnexpectedEnumValueException;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class ExecutionStatusConverter implements AttributeConverter<ExecutionStatus, String> {

    @Override
    public String convertToDatabaseColumn(ExecutionStatus valor) {
        return valor == null ? null : valor.toString();
    }

    @Override
    public ExecutionStatus convertToEntityAttribute(String id) {
        try {
            return (id == null) ? null : ExecutionStatus.valueOf(id);
        }
        catch (IllegalArgumentException e) {
            throw new UnexpectedEnumValueException(id);
        }
    }
}