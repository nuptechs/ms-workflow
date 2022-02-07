package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.gerarOrdemServico.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.UidGenerator;
import com.cloudsupport.business.ws.Uid;
import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import com.empresa.arquetipoService.persistence.entity.SituacaoOrdemServico;
import com.empresa.arquetipoService.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import com.empresa.arquetipoService.remote.notificacoes.enviarNotificacaoEmail.Params;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;

@Service
public class GerarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public RetornoV1 gerar(ParamsV1 params) {

        // Valida
        if (StringUtils.isEmpty(params.getDescricao()))
            throw new BusinessException("Informe a descrição do pedido.");

        // Gera o protocolo
        String protocolo = "OS" + Long.toHexString(UidGenerator.get().next()).toUpperCase();

        // Cadastra
        OrdemServico os = new OrdemServico();
        os.setProtocolo(protocolo);
        os.setDescricao(params.getDescricao());
        os.setPrioridade(Boolean.TRUE.equals(params.getPrioridade()));
        os.setSituacaoOrdemServico(SituacaoOrdemServico.ABERTA);
        os.setDataAbertura(OffsetDateTime.now());
        os.persist();

        // Exemplo de notificacao
        Uid uid = emailRemote.enviar(
                new Params("para","titulo", "<p>texto</p>"));
        logger.info("Foi gerada a notificação por email uid=" + uid.getUid());

        return new RetornoV1(os.getProtocolo());
    }
}
