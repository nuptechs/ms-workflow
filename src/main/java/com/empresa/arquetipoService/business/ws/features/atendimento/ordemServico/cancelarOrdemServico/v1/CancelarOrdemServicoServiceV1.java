package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.cancelarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.Executor;
import com.empresa.arquetipoService.persistence.entity.MotivoCancelamento;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class CancelarOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void cancelar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Valida
        validar(os);

        // Altera
        if (os.getDataCancelamento() == null) { // Evita duplo cancelamento
            os.setSituacaoOrdemServico(SituacaoOrdemServico.CANCELADA);
            os.setDataCancelamento(OffsetDateTime.now());
            os.setObservacaoCancelamento(params.getObservacao());
            os.setMotivoCancelamento(MotivoCancelamento.DUPLICIDADE); // TODO receber como param
            os.merge();
        }
    }

    private void validar(OrdemServico os) {
        switch (os.getSituacaoOrdemServico()) {
            case ABERTA:
            case EM_ANDAMENTO:
            case CANCELADA:
                return;
            case EXECUTADA:
                throw new BusinessException("Ordem de Serviço não pode ser cancelada pois ela foi executada.");
            case ATESTADA:
            case GLOSADA:
                throw new BusinessException("Ordem de Serviço não pode ser cancelada pois ela foi fechada.");
            default:
                throw new RuntimeException("Situação não mapeada");
        }
    }
}
