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

        // Altera
        if (os.getDataCancelamento() == null) { // Evita duplo cancelamento
            os.setSituacaoOrdemServico(SituacaoOrdemServico.CANCELADA);
            os.setDataCancelamento(OffsetDateTime.now());
            os.setObservacaoCancelamento(params.getObservacao());
            os.setMotivoCancelamento(MotivoCancelamento.DUPLICIDADE); // TODO receber como param
            os.merge();
        }
    }
}
