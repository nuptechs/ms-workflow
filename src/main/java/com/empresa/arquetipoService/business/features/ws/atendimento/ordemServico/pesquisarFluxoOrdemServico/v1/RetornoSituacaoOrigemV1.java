package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarFluxoOrdemServico.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetornoSituacaoOrigemV1 {
    private Integer situacaoId;
    private String situacaoDescricao;

    List<RetornoSituacaoDestinoV1> situacoesDestino;
}
