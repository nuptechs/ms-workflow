package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.encaminharOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ParamsV1 {
    private Long executorUid;
    private String observacao;
}
