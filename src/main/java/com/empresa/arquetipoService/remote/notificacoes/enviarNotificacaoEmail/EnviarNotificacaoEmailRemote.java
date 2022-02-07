package com.empresa.arquetipoService.remote.notificacoes.enviarNotificacaoEmail;

import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.components.WebClientComponent;
import com.cloudsupport.remote.BaseRemote;
import com.cloudsupport.remote.Remote;
import org.springframework.http.MediaType;

import javax.inject.Inject;

@Remote
public class EnviarNotificacaoEmailRemote extends BaseRemote {

    @Inject
    private WebClientComponent webClient;

    public Uid enviar(Params params) {
        return webClient
                .authenticatedPost("/v1/notificacoes/enviarNotificacaoEmail")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(params)
                .retrieve()
                .bodyToMono(Uid.class)
                .block();
    }
}
