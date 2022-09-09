package com.empresa.arquetipo.business.features.ws.ordemServico.encaminharOrdemServico.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.empresa.arquetipo.business.common.ordemServico.FluxoOrdemServicoComponent;
import com.empresa.arquetipo.persistence.entity.Executor;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import com.empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class EncaminharOrdemServicoServiceV1 extends BaseService {

    @Inject
    private FluxoOrdemServicoComponent fluxoComponent;
    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public void encaminhar(EncaminharOrdemServicoParamsV1 params) {

        // Valida
        if (params.getExecutorId() == null)
            throw new BusinessException("Informe o executor");

        // Pesquisa a OS
        OrdemServico os = findByAttr(OrdemServico.class, "protocolo", params.getProtocolo())
                .orElseThrow(() -> new BusinessException("Ordem de Serviço não encontrada"));

        // Pesquisa o Executor
        Executor executor = findByUid(Executor.class, params.getExecutorId())
                .orElseThrow(() -> new BusinessException("Executor não encontrado"));

        // Valida se já está encaminhada para esse mesmo executor (evita sobrescrita dos dados)
        if (os.getExecutor() != null && executor.equals(os.getExecutor()))
            return;

        // Valida o fluxo
        SituacaoOrdemServico atual = os.getSituacaoOrdemServico();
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
