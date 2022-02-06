package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v3;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class RetornoV3 {
    private Long total;
    private Integer de;
    private Integer ate;
    private List<RetornoOrdemServicoV3> lista;
}
