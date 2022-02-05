package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetornoSituacaoDestinoV1 {
    private Integer situacaoId;
    private String situacaoDescricao;
}
