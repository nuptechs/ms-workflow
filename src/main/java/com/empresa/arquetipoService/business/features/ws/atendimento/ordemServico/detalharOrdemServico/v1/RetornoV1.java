package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.detalharOrdemServico.v1;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class RetornoV1 {
    private String protocolo;
    private String descricao;

    private Integer situacaoOrdemServicoId;
    private String situacaoOrdemServicoDescricao;

    private OffsetDateTime dataAbertura;

    private Long executorUid;
    private String executorNome;

    private Boolean prioridade;
}
