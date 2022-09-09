package com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail;

import com.cloudsupport.business.UidGenerator;
import com.cloudsupport.business.ws.Uid;
import com.cloudsupport.components.WebClientComponent;
import com.cloudsupport.remote.BaseRemote;
import com.cloudsupport.remote.Remote;

import javax.inject.Inject;

@Remote
public class EnviarNotificacaoEmailRemote extends BaseRemote {

    @Inject
    private WebClientComponent webClient;

    public Uid enviar(EnviarNotificacaoEmailParams params) {
        return new Uid(UidGenerator.get().next());
//        return webClient
//                .authenticatedPost("/v1/notificacoes/enviarNotificacaoEmail")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(params)
//                .retrieve()
//                .bodyToMono(Uid.class)
//                .timeout(Duration.ofSeconds(5))
//                .block();
    }
}
