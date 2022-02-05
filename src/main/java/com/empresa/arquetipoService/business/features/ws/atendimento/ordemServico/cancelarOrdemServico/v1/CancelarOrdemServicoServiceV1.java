package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.cancelarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.business.common.atendimento.FluxoOrdemServicoComponent;
import com.empresa.arquetipoService.persistence.entity.MotivoCancelamento;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class CancelarOrdemServicoServiceV1 extends BaseFeatureService {

    @Inject
    private FluxoOrdemServicoComponent fluxo;

    @Transactional
    public void cancelar(ParamsV1 params) {

        // Valida o enum
        MotivoCancelamento mc = MotivoCancelamento
                .getEnum(params.getMotivoCancelamentoId())
                .orElseThrow(() -> new BusinessException("Informe um Motivo de Cancelamento válido."));

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Ja cancelada (evita sobrescrita dos dados)
        if (os.getDataCancelamento() != null)
            return;

        // Valida
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!fluxo.getDestinos(atual).contains(SituacaoOrdemServico.CANCELADA))
            throw new BusinessException("Ordem de Serviço não pode ser cancelada pois ela está " + atual.getDescricao());

        // Altera
        os.setSituacaoOrdemServico(SituacaoOrdemServico.CANCELADA);
        os.setDataCancelamento(OffsetDateTime.now());
        os.setObservacaoCancelamento(params.getObservacao());
        os.setMotivoCancelamento(mc);
        os.merge();
    }
}