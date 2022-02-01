package com.empresa.arquetipoService.business.ws.features.atendimento.executor.pesquisarExecutores.v1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
public class PesquisarExecutoresV1OutExecutorDTO {
    private String            nome;
    private OffsetDateTime    dataInativacao;
}
