package com.empresa.arquetipoService.business.features.ws.atendimento.ordemServico.pesquisarOrdensServico.v3;

import com.empresa.arquetipoService.persistence.entity.OrdemServico;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.BeanUtils;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.function.Function;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetornoOrdemServicoV3 {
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

    // Converter
    public static Function<OrdemServico, RetornoOrdemServicoV3> fromEntity() {
        return o -> {
            RetornoOrdemServicoV3 dto = new RetornoOrdemServicoV3();
            BeanUtils.copyProperties(o,dto);
            dto.setSituacaoOrdemServicoId(o.getSituacaoOrdemServico().getId());
            dto.setSituacaoOrdemServicoDescricao(o.getSituacaoOrdemServico().getDescricao());

            if (o.getMotivoCancelamento() != null) {
                dto.setMotivoCancelamentoId(o.getMotivoCancelamento().getId());
                dto.setMotivoCancelamentoDescricao(o.getMotivoCancelamento().getDescricao());
            }

            if (o.getExecutor() != null) {
                dto.setExecutorUid(o.getExecutor().getUid());
                dto.setExecutorNome(o.getExecutor().getNome());
            }

            return  dto;
        };
    }
}
