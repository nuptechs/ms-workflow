package com.empresa.arquetipo.business.features.ws.ordemServico.executarOrdemServico.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipo.business.common.ordemServico.FluxoOrdemServicoComponent;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import com.empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class ExecutarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxoComponent;
    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public void executar(ExecutarOrdemServicoParamsV1 params) {

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));

        // Valida se já está executada (evita sobrescrita dos dados)
        if (os.getDataExecucao() != null)
            return;

        // Valida o fluxo
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
        if (!(fluxoComponent.getDestinos(atual).contains(SituacaoOrdemServico.EXECUTADA))) {
            throw new BusinessException("Ordem de Serviço não pode ser marcada como executada pois ela está "
                    + atual.getDescricao());
        }

        // Altera
        os.setSituacaoOrdemServico(SituacaoOrdemServico.EXECUTADA);
        os.setDataExecucao(OffsetDateTime.now());
        os.merge();

        // Notifica
        emailRemote.enviar(new EnviarNotificacaoEmailParams(
                os.getEmail(),
                "Ordem de Serviço concluída",
                "<p>Sua Ordem de Serviço " + os.getProtocolo() + " já foi atendida!</p>"));
    }
}
