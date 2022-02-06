package com.empresa.arquetipoService.business.features.ws.notificacoes.solicitacao.enviarNotificacaoEmail.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParamsV1 {
    private String para;
    private String titulo;
    private String textoHtml;
}
