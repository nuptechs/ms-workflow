package dominio.arquetipo.services.web.ordemServico.cancelarOrdemServico.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import dominio.arquetipo.persistence.entities.MotivoCancelamento;
import dominio.arquetipo.persistence.entities.OrdemServico;
import dominio.arquetipo.persistence.entities.SituacaoOrdemServico;
import dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import dominio.arquetipo.services.common.ordemServico.FluxoOrdemServicoComponent;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;
import java.util.Objects;

@Service
public class CancelarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxo;
    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public void cancelar(CancelarOrdemServicoParamsV1 params) {

        // Valida o enum
        MotivoCancelamento mc = MotivoCancelamento
                .getEnum(params.getMotivoCancelamentoId())
                .orElseThrow(() -> new BusinessException("Informe um Motivo de Cancelamento válido."));

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();

        // Evita erro se repetição do request (idempotência)
        if (os.getDataCancelamento() != null && atual == SituacaoOrdemServico.CANCELADA
                && Objects.equals(os.getMotivoCancelamento(), mc))
            return;

        // Valida o fluxo
        if (!fluxo.getDestinos(atual).contains(SituacaoOrdemServico.CANCELADA))
            throw new BusinessException("Ordem de Serviço não pode ser cancelada pois ela está " + atual.getDescricao());

        // Altera
        os.setSituacaoOrdemServico(SituacaoOrdemServico.CANCELADA);
        os.setDataCancelamento(OffsetDateTime.now());
        os.setMotivoCancelamento(mc);
        os.merge();

        // Notifica
        emailRemote.enviar(new EnviarNotificacaoEmailParams(
                os.getEmail(),
                "Ordem de Serviço cancelada",
                "<p>Sua Ordem de Serviço " + os.getProtocolo() + " foi cancelada pelo " +
                        "seguinte motivo: " + os.getMotivoCancelamento().getDescricao() + "</p>."));
    }
}
