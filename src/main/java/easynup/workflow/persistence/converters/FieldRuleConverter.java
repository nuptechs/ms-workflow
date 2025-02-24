package easynup.workflow.persistence.converters;

import cloudsupport.persistence.UnexpectedEnumValueException;
import easynup.workflow.persistence.entities.FieldRule;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class FieldRuleConverter implements AttributeConverter<FieldRule, Integer> {

    @Override
    public Integer convertToDatabaseColumn(FieldRule valor) {
        return valor == null ? null : valor.getId();
    }

    @Override
    public FieldRule convertToEntityAttribute(Integer id) {
        return (id == null) ? null : FieldRule.getEnum(id)
                .orElseThrow(() -> new UnexpectedEnumValueException(id));
    }
}