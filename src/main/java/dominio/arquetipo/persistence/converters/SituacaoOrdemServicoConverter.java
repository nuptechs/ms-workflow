package dominio.arquetipo.persistence.converters;

import cloudsupport.persistence.UnexpectedEnumValueException;
import dominio.arquetipo.persistence.entities.SituacaoOrdemServico;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class SituacaoOrdemServicoConverter implements AttributeConverter<SituacaoOrdemServico, Integer> {

    @Override
    public Integer convertToDatabaseColumn(SituacaoOrdemServico valor) {
        return valor == null ? null : valor.getId();
    }

    @Override
    public SituacaoOrdemServico convertToEntityAttribute(Integer id) {
        return (id == null) ? null : SituacaoOrdemServico.getEnum(id)
                .orElseThrow(() -> new UnexpectedEnumValueException(id));
    }
}