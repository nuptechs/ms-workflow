package com.empresa.arquetipoService.business.features.ws.notificacoes.solicitacao.enviarNotificacaoEmail;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.business.ws.Ws;
import com.empresa.arquetipoService.business.features.ws.notificacoes.solicitacao.enviarNotificacaoEmail.v1.EnviarNotificacaoEmailServiceV1;
import com.empresa.arquetipoService.business.features.ws.notificacoes.solicitacao.enviarNotificacaoEmail.v1.ParamsV1;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import javax.inject.Inject;

/**
 * OBSERVAÇÃO:
 * Essa funcionalidade não está completa. Visa apenas demonstrar o recurso de Remotes
 * do Cloudsupport. Supõe-se que esse módulo de Notificações estaria implementado em
 * outro microsserviço, tal que as funcionalidade(s) do módulo de Atendimento chamam
 * Notificações por meio de Remotes.
 */
@Ws
public class EnviarNotificacaoEmailWs extends BaseWs {

    @Inject
    private EnviarNotificacaoEmailServiceV1 serviceV1;

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "TODO - Regista uma notificação de e-mail. O envio ocorre pela fila de processamento.")
    public Uid enviar(@RequestBody ParamsV1 params) {
        return serviceV1.enviar(params);
    }
}
