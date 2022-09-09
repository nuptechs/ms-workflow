package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v3;

import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
public class PesquisarExecutoresExecutorV3 {
    private Long uid;
    private String nome;
    private OffsetDateTime dataInativacao;
    private Integer tipoExecutorId;
    private String tipoExecutorDescricao;
}
