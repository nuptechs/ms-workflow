package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class RetornoExecutorV1 {
    private String         uid; // JavaScript does not support 64bit numbers (max number is 2^53 - 1)
    private String         nome;
    private OffsetDateTime dataInativacao;
}
