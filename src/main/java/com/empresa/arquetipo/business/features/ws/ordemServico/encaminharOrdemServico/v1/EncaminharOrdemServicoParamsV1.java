package com.empresa.arquetipo.business.features.ws.ordemServico.encaminharOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EncaminharOrdemServicoParamsV1 {
    private String protocolo;
    private Long executorId;
    private String observacao;
}
