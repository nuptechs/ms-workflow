package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.executarOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.business.common.atendimento.FluxoOrdemServicoComponent;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class ExecutarOrdemServicoServiceV1 extends BaseFeatureService {

    @Inject
    private FluxoOrdemServicoComponent fluxo;

    @Transactional
    public void executar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        // Ja executada (evita sobrescrita dos dados)
        if (os.getDataExecucao() != null)
            return;

        // Valida
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!fluxo.getDestinos(atual).contains(SituacaoOrdemServico.EXECUTADA))
            throw new BusinessException("Ordem de Serviço não pode ser executada pois ela está " + atual.getDescricao());
        // Altera
        os.setSituacaoOrdemServico(SituacaoOrdemServico.EXECUTADA);
        os.setDataExecucao(OffsetDateTime.now());
        os.setValorOrcamento(params.getValorOrcamento());
        os.merge();
    }
}
