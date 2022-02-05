package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.executarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class ExecutarOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void executar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Valida
        validar(os);

        // Altera
        if (os.getDataExecucao() == null) { // Evita dupla execucao
            os.setSituacaoOrdemServico(SituacaoOrdemServico.EXECUTADA);
            os.setDataExecucao(OffsetDateTime.now());
            os.setValorOrcamento(params.getValorOrcamento());
            os.merge();
        }
    }

    private void validar(OrdemServico os) {
        switch (os.getSituacaoOrdemServico()) {
            case ABERTA:
                throw new BusinessException("Ordem de Serviço não pode ser executada pois ela não foi encaminhada.");
            case EM_ANDAMENTO:
                return;
            case CANCELADA:
                throw new BusinessException("Ordem de Serviço não pode ser executada pois ela foi cancelada.");
            case EXECUTADA:
                return;
            case ATESTADA:
            case GLOSADA:
                throw new BusinessException("Ordem de Serviço não pode ser executada pois ela foi fechada.");
            default:
                throw new RuntimeException("Situação não mapeada");
        }
    }
}
