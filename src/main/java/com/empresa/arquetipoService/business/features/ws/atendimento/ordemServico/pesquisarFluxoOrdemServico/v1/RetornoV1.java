package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RetornoV1 {
    private List<RetornoSituacaoOrigemV1> situacoesOrigem;
}
