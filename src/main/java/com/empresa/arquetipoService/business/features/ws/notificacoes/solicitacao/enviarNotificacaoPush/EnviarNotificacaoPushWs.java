package com.empresa.arquetipoService.business.features.ws.notificacoes.solicitacao.enviarNotificacaoPush;

import com.cloudsupport.business.ws.ApiVersion;
import com.cloudsupport.business.ws.BaseWs;
import com.cloudsupport.business.ws.Ws;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.PostMapping;

@Ws
public class EnviarNotificacaoPushWs extends BaseWs {

    @PostMapping
    @ApiVersion(1)
    @Operation(summary = "TODO - Regista uma notificação de PUSH. O envio ocorre pela fila de processamento.")
    public void enviar() {
        return;
    }
}
