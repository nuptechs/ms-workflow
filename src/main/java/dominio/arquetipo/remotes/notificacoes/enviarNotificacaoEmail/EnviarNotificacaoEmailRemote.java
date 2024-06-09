package dominio.arquetipo.remotes.notificacoes.enviarNotificacaoEmail;

import cloudsupport.components.WebClientComponent;
import cloudsupport.remotes.BaseRemote;
import cloudsupport.remotes.Remote;
import cloudsupport.services.Uid;
import cloudsupport.services.UidGenerator;
import jakarta.inject.Inject;
import org.apache.commons.lang3.StringUtils;

@Remote
public class EnviarNotificacaoEmailRemote extends BaseRemote {

    @Inject
    private WebClientComponent webClient;

    public Uid enviar(EnviarNotificacaoEmailParams params) {
        if (StringUtils.isNotEmpty(params.getPara())) {
            return new Uid(UidGenerator.nextLong());
    //      return webClient
    //                .authenticatedPost("/notificacoes/enviarNotificacaoEmail.v1")
    //                .contentType(MediaType.APPLICATION_JSON)
    //                .bodyValue(params)
    //                .retrieve()
    //                .bodyToMono(Uid.class)
    //                .timeout(Duration.ofSeconds(5))
    //                .block();
        }
        return null;
    }
}
