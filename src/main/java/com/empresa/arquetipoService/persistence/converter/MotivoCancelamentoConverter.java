package com.empresa.arquetipoService.persistence.converter;

import com.cloudsupport.persistence.UnexpectedEnumValueException;
import com.empresa.arquetipoService.persistence.entity.MotivoCancelamento;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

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