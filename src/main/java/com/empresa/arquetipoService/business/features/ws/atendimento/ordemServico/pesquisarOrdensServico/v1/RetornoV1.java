package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class RetornoV1 {
    private List<RetornoOrdemServicoV1> lista;
}
