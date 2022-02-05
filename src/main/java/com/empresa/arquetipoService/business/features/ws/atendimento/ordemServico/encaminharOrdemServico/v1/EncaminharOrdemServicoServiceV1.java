package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.encaminharOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.business.common.atendimento.FluxoOrdemServicoComponent;
import com.empresa.arquetipoService.persistence.entity.Executor;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class EncaminharOrdemServicoServiceV1 extends BaseFeatureService {

    @Inject
    private FluxoOrdemServicoComponent fluxo;

    @Transactional
    public void encaminhar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        Executor executor = findByUid(Executor.class, params.getExecutorUid())
                .filter(e -> e.getDataInativacao() == null) // Somente ativos
                .orElseThrow(() -> new BusinessException("Executor não encontrado."));

        // Ja encaminhada para esse executor (evita sobrescrita dos dados)
        if (executor.equals(os.getExecutor()))
            return;

        // Valida
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!fluxo.getDestinos(atual).contains(SituacaoOrdemServico.EM_ANDAMENTO))
            throw new BusinessException("Ordem de Serviço não pode ser encaminhada pois ela está " + atual.getDescricao());

        // A OS pode ser reencaminhada N vezes
        os.setSituacaoOrdemServico(SituacaoOrdemServico.EM_ANDAMENTO);
        os.setDataEncaminhamento(OffsetDateTime.now());
        os.setObservacaoEncaminhamento(params.getObservacao());
        os.setExecutor(executor);
        os.merge();
    }
}
