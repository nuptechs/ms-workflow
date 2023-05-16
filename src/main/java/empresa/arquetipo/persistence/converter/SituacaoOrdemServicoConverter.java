package empresa.arquetipo.persistence.converter;

import cloudsupport.persistence.UnexpectedEnumValueException;
import empresa.arquetipo.persistence.entity.SituacaoOrdemServico;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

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