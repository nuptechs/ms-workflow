package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetornoOrdemServicoV1 {
    private String protocolo;
    private String descricao;

    private Integer situacaoOrdemServicoId;
    private String situacaoOrdemServicoDescricao;

    private OffsetDateTime dataAbertura;
    private OffsetDateTime dataEncaminhamento;
    private OffsetDateTime dataExecucao;
    private OffsetDateTime dataCancelamento;
    private OffsetDateTime dataAteste;
    private OffsetDateTime dataGlosa;

    private Integer motivoCancelamentoId;
    private String motivoCancelamentoDescricao;

    private String observacaoCancelamento;
    private String observacaoEncaminhamento;
    private String observacaoGlosa;

    private BigDecimal valorOrcamento;
    private BigDecimal valorAprovado;

    private Long executorUid;
    private String executorNome;

    private Boolean prioridade;
}
