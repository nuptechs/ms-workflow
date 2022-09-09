package com.empresa.arquetipo.business.features.ws.ordemServico.cancelarOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CancelarOrdemServicoParamsV1 {
    private String protocolo;
    private Integer motivoCancelamentoId;
}
