package com.empresa.arquetipo.business.features.ws.ordemServico.gerarOrdemServico.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.BusinessException;
import com.cloudsupport.business.UidGenerator;
import com.empresa.arquetipo.persistence.entity.OrdemServico;
import com.empresa.arquetipo.persistence.entity.SituacaoOrdemServico;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.inject.Inject;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class GerarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public GerarOrdemServicoRetornoV1 gerar(GerarOrdemServicoParamsV1 params) {

        // Faz as validações
        this.validar(params);

        // Gera o protocolo
        String protocolo = "OS" + Long.toHexString(UidGenerator.get().next()).toUpperCase();

        // Cadastra
        OrdemServico os = new OrdemServico();
        os.setProtocolo(protocolo);
        os.setDescricao(params.getDescricao());
        os.setDataAbertura(OffsetDateTime.now());
        os.setSituacaoOrdemServico(SituacaoOrdemServico.ABERTA);
        os.setEmail(params.getEmail());
        os.persist(); // Active Record

        // Notifica
        emailRemote.enviar(new EnviarNotificacaoEmailParams(
                params.getEmail(),
                "Nova Ordem de Serviço",
                "<p>Sua Ordem de Serviço foi recebida com sucesso. Protocolo <b>" +
                        os.getProtocolo() + "</b></p>."));

        return new GerarOrdemServicoRetornoV1(protocolo);
    }

    private void validar(GerarOrdemServicoParamsV1 params) {
        if (StringUtils.isEmpty(params.getDescricao())) {
            throw new BusinessException("Informe a descrição do pedido");
        }

        List<Long> protocolo = em().createQuery("SELECT protocolo FROM OrdemServico WHERE descricao = :descricao") // JPQL
                .setParameter("descricao", params.getDescricao())
                .getResultList();

        if (protocolo != null && !protocolo.isEmpty())
            throw new BusinessException("Ordem de Serviço já cadastrada, UID " + protocolo.get(0));
    }
}
