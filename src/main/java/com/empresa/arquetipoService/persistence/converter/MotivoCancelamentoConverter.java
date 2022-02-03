package com.empresa.arquetipoService.persistence.converter;

import com.empresa.arquetipoService.persistence.entity.MotivoCancelamento;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;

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
        return MotivoCancelamento.getEnum(id);
    }
}