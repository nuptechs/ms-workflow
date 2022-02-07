package com.empresa.arquetipoService.remote.notificacoes.enviarNotificacaoEmail;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Params {
    private String para;
    private String titulo;
    private String textoHtml;
}
