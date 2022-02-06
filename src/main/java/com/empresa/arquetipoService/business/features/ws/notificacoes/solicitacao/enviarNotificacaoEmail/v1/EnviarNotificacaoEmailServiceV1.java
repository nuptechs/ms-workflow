package com.empresa.arquetipoService.business.features.ws.notificacoes.solicitacao.enviarNotificacaoEmail.v1;

import com.cloudsupport.business.BaseService;
import com.cloudsupport.business.UidGenerator;
import com.cloudsupport.business.ws.Uid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * OBSERVAÇÃO:
 * Essa funcionalidade não está completa. Visa apenas demonstrar o recurso de Remotes
 * do Cloudsupport. Supõe-se que esse módulo de Notificações estaria implementado em
 * outro microsserviço, tal que as funcionalidade(s) do módulo de Atendimento chamam
 * Notificações por meio de Remotes.
 */
@Service
public class EnviarNotificacaoEmailServiceV1 extends BaseService {

    @Transactional
    public Uid enviar(ParamsV1 params) {

        logger.info("Solicitação de envio de e-mail recebida:\n" +
                "\tpara: " + params.getPara() + "\n" +
                "\ttitulo: " + params.getTitulo() + "\n" +
                "\ttextoHtml: " + params.getTextoHtml());

        // Exemplo de Uid da solicitação
        return new Uid(UidGenerator.get().next());
    }
}
