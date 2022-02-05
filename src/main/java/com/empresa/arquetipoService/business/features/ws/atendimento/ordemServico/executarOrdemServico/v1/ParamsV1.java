package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.executarOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ParamsV1 {
    private String protocolo;
    private BigDecimal valorOrcamento;
}
