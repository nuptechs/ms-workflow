package com.empresa.arquetipoService.business.features.ws.atendimento.executor.pesquisarExecutores.v2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class RetornoExecutorV2 {
    private Long           uid;
    private String         nome;
    private OffsetDateTime dataInativacao;
}
