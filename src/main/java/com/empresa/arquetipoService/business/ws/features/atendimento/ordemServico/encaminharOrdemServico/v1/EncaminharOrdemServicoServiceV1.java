package com.empresa.arquetipoService.business.ws.features.atendimento.ordemServico.encaminharOrdemServico.v1;

import com.cloudsupport.business.BaseFeatureService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipoService.persistence.entity.Executor;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
public class EncaminharOrdemServicoServiceV1 extends BaseFeatureService {

    @Transactional
    public void encaminhar(String protocolo, ParamsV1 params) {

        // Consulta
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", protocolo)
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada."));

        Executor executor = findByUid(Executor.class, params.getExecutorUid())
                .filter(e -> e.getDataInativacao() == null) // Somente ativos
                .orElseThrow(() -> new BusinessException("Executor não encontrado."));

        // Valida
        validar(os);

        // A OS pode ser reencaminhada N vezes
        if (!executor.equals(os.getExecutor())) { // Evita duplo encaminhamento para mesmo executor
            os.setSituacaoOrdemServico(SituacaoOrdemServico.EM_ANDAMENTO);
            os.setDataEncaminhamento(OffsetDateTime.now());
            os.setObservacaoEncaminhamento(params.getObservacao());
            os.setExecutor(executor);
            os.merge();
        }
    }

    private void validar(OrdemServico os) {
        switch (os.getSituacaoOrdemServico()) {
            case ABERTA:
            case EM_ANDAMENTO:
                return;
            case CANCELADA:
                throw new BusinessException("Ordem de Serviço não pode ser encaminhada pois ela foi cancelada.");
            case EXECUTADA:
                throw new BusinessException("Ordem de Serviço não pode ser encaminhada pois ela foi executada.");
            case ATESTADA:
            case GLOSADA:
                throw new BusinessException("Ordem de Serviço não pode ser encaminhada pois ela foi fechada.");
            default:
                throw new RuntimeException("Situação não mapeada");
        }
    }
}
