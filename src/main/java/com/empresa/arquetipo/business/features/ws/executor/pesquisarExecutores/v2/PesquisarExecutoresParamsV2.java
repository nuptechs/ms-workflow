package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v2;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresParamsV2 {
    // Filtros
    private Integer tipoExecutorId;
    private String nome;

    // Paginacao
    private Integer de;
    private Integer qtd;

    // Ordenacaao
    private String ordem;
}
