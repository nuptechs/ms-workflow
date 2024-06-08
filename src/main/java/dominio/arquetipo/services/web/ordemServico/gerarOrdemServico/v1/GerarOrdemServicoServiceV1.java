package dominio.arquetipo.services.web.ordemServico.gerarOrdemServico.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.UidGenerator;
import dominio.arquetipo.persistence.entities.OrdemServico;
import dominio.arquetipo.persistence.entities.SituacaoOrdemServico;
import dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailParams;
import dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail.EnviarNotificacaoEmailRemote;
import jakarta.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.EmailValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class GerarOrdemServicoServiceV1 extends BaseService {

    @Inject
    private EnviarNotificacaoEmailRemote emailRemote;

    @Transactional
    public GerarOrdemServicoRetornoV1 gerar(GerarOrdemServicoParamsV1 params) {

        // Valida
        this.validar(params);

        // Gera o protocolo
        String protocolo = "OS" + Long.toHexString(UidGenerator.nextLong()).toUpperCase();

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

        if (!StringUtils.isEmpty(params.getEmail())) {
            // Validador mais restritivo que a RFC
            // https://gist.github.com/cjaoude/fd9910626629b53c4d25
            if (!EmailValidator.getInstance().isValid(params.getEmail()))
                throw new BusinessException("Informe um e-mail válido");
        }

        List<Long> protocolo = em().createQuery("SELECT protocolo FROM OrdemServico WHERE descricao = :descricao") // JPQL
                .setParameter("descricao", params.getDescricao())
                .getResultList();

        if (protocolo != null && !protocolo.isEmpty())
            throw new BusinessException("Ordem de Serviço já cadastrada, UID " + protocolo.get(0));
    }
}
