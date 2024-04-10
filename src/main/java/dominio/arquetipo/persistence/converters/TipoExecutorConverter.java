package dominio.arquetipo.persistence.converters;

import cloudsupport.persistence.UnexpectedEnumValueException;
import dominio.arquetipo.persistence.entities.TipoExecutor;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class TipoExecutorConverter implements AttributeConverter<TipoExecutor, Integer> {

    @Override
    public Integer convertToDatabaseColumn(TipoExecutor valor) {
        return (valor == null ? null : valor.getId());
    }

    @Override
    public TipoExecutor convertToEntityAttribute(Integer id) {
        return (id == null ? null : TipoExecutor.getEnum(id)
                .orElseThrow(() -> new UnexpectedEnumValueException(id)));
    }
}
