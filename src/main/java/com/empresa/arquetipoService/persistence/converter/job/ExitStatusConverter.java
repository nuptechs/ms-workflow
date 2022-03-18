package com.empresa.arquetipoService.persistence.converter.job;

import com.cloudsupport.business.job.ExitStatus;
import com.cloudsupport.persistence.UnexpectedEnumValueException;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter(autoApply = true)
public class ExitStatusConverter implements AttributeConverter<ExitStatus, String> {

    @Override
    public String convertToDatabaseColumn(ExitStatus valor) {
        return valor == null ? null : valor.toString();
    }

    @Override
    public ExitStatus convertToEntityAttribute(String id) {
        try {
            return (id == null) ? null : ExitStatus.valueOf(id);
        }
        catch (IllegalArgumentException e) {
            throw new UnexpectedEnumValueException(id);
        }
    }
}