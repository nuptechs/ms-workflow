package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetornoOrdemServicoV1 {
    private String protocolo;
    private String descricao;
    private String situacaoOrdemServicoDescricao;
    private OffsetDateTime dataAbertura;
    private String executorNome;
    private Boolean prioridade;
}
