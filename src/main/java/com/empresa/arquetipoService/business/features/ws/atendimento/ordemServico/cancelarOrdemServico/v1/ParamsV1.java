package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.cancelarOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParamsV1 {
    private String protocolo;
    private Integer motivoCancelamentoId;
    private String observacao;
}
