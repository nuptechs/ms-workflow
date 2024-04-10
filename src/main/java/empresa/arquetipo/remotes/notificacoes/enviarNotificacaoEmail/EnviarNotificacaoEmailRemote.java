package empresa.arquetipo.remotes.notificacoes.enviarNotificacaoEmail;

import cloudsupport.business.UidGenerator;
import cloudsupport.business.ws.Uid;
import cloudsupport.components.WebClientComponent;
import cloudsupport.remote.BaseRemote;
import cloudsupport.remote.Remote;

import javax.inject.Inject;

@Remote
public class EnviarNotificacaoEmailRemote extends BaseRemote {

    @Inject
    private WebClientComponent webClient;

    public Uid enviar(EnviarNotificacaoEmailParams params) {
        return new Uid(UidGenerator.get().next());
//        return webClient
//                .authenticatedPost("/notificacoes/enviarNotificacaoEmail.v1")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(params)
//                .retrieve()
//                .bodyToMono(Uid.class)
//                .timeout(Duration.ofSeconds(5))
//                .block();
    }
}
