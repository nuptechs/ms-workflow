package com.empresa.arquetipo.remote.notificacoes.enviarNotificacaoEmail;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EnviarNotificacaoEmailParams {
    private String para;
    private String titulo;
    private String textoHtml;
}
