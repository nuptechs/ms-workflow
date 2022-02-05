package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.atestarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.MotivoCancelamento;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class AtestarOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void atestar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Valida
        validar(os);

        // Altera
        if (os.getDataAteste() == null) { // Evita duplo ateste
            os.setSituacaoOrdemServico(SituacaoOrdemServico.ABERTA);
            os.setDataAteste(OffsetDateTime.now());
            os.setValorAprovado(params.getValorAprovado());
            os.merge();
        }
    }

    private void validar(OrdemServico os) {
        switch (os.getSituacaoOrdemServico()) {
            case ABERTA:
            case EM_ANDAMENTO:
                throw new BusinessException("Ordem de Serviço não pode ser atestada pois ainda não foi executada.");
            case CANCELADA:
                throw new BusinessException("Ordem de Serviço não pode ser atestada pois ela foi cancelada.");
            case EXECUTADA:
            case ATESTADA:
                return;
            case GLOSADA:
                throw new BusinessException("Ordem de Serviço não pode ser atestada pois ela foi fechada.");
            default:
                throw new RuntimeException("Situação não mapeada");
        }
    }
}
