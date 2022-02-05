package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class RetornoV2 {
    private Long total;
    private Integer de;
    private Integer ate;
    private List<RetornoOrdemServicoV2> lista;
}
