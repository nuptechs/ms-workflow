package dominio.arquetipo.services.web.ordemServico.executarOrdemServico.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import dominio.arquetipo.persistence.entities.OrdemServico;
import dominio.arquetipo.persistence.entities.SituacaoOrdemServico;
import dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import dominio.arquetipo.services.common.ordemServico.FluxoOrdemServicoComponent;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();

        // Valida repetição
        if (atual == SituacaoOrdemServico.EXECUTADA)
            throw new BusinessException("Ordem de Serviço já foi marcada como executada");

        // Valida o fluxo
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
