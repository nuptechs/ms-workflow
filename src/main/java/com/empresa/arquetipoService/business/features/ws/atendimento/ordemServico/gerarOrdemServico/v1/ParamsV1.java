package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.gerarOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParamsV1 {
    private String descricao;
    private Boolean prioridade = false;
}
