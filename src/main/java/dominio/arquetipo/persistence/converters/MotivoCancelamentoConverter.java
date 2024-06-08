package dominio.arquetipo.persistence.converters;

import cloudsupport.persistence.UnexpectedEnumValueException;
import dominio.arquetipo.persistence.entities.MotivoCancelamento;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class MotivoCancelamentoConverter implements AttributeConverter<MotivoCancelamento, Integer> {

    @Override
    public Integer convertToDatabaseColumn(MotivoCancelamento valor) {
        return valor == null ? null : valor.getId();
    }

    @Override
    public MotivoCancelamento convertToEntityAttribute(Integer id) {
        return (id == null) ? null : MotivoCancelamento.getEnum(id)
                .orElseThrow(() -> new UnexpectedEnumValueException(id));
    }
}