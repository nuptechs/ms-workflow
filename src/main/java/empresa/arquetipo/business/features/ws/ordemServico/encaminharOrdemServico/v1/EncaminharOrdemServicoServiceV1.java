package empresa.arquetipo.business.features.ws.ordemServico.encaminharOrdemServico.v1;

import cloudsupport.business.BaseService;
import cloudsupport.business.BusinessException;
import empresa.arquetipo.business.common.ordemServico.FluxoOrdemServicoComponent;
import empresa.arquetipo.persistence.entity.Executor;
import empresa.arquetipo.persistence.entity.OrdemServico;
import empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;
import java.util.Objects;

@Service
public class EncaminharOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxoComponent;
    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public void encaminhar(EncaminharOrdemServicoParamsV1 params) {

        // Valida
        if (params.getExecutorUid() == null)
            throw new BusinessException("Informe o executor");

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));

        // Pesquisa o Executor
        Executor executor = findByUid(Executor.class, params.getExecutorUid())
                .orElseThrow(() -> new BusinessException("Executor não encontrado"));
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();

        // Evita erro se repetição do request (idempotência)
        if (os.getDataExecucao() != null && atual == SituacaoOrdemServico.EM_ANDAMENTO
                && Objects.equals(os.getExecutor(),executor)
                && Objects.equals(os.getObservacaoEncaminhamento(), params.getObservacao()))
            return;

        // Valida o fluxo
        if (!(fluxoComponent.getDestinos(atual).contains(SituacaoOrdemServico.EM_ANDAMENTO))) {
            throw new BusinessException("Ordem de Serviço não pode ser encaminhada pois ela está "
                    + atual.getDescricao());
        }

        // Altera
        os.setDataEncaminhamento(OffsetDateTime.now());
        os.setExecutor(executor);
        os.setSituacaoOrdemServico(SituacaoOrdemServico.EM_ANDAMENTO);
        os.setObservacaoEncaminhamento(params.getObservacao());
        os.merge();

        // Notifica
        emailRemote.enviar(new EnviarNotificacaoEmailParams(
                os.getEmail(),
                "Ordem de Serviço em atendimento",
                "<p>Nossa equipe está atendendo sua Ordem de Serviço " + os.getProtocolo() + ". " +
                        "Te avisaremos assim que for concluída.</p>"));
    }
}
