package com.empresa.arquetipo.business.features.ws.ordemServico.cancelarOrdemServico.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipo.business.common.ordemServico.FluxoOrdemServicoComponent;
import com.empresa.arquetipo.persistence.entity.MotivoCancelamento;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import com.empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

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

        // Valida se já está cancelada (evita sobrescrita dos dados)
        if (os.getDataCancelamento() != null)
            return;

        // Valida o fluxo
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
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
