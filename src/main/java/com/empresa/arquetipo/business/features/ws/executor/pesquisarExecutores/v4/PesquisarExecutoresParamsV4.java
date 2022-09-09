package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v4;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresParamsV4 {
    // Filtros
    private Integer tipoExecutorId;
    private String nome;

    // Paginacao
    private Integer de;
    private Integer qtd;

    // Ordenacaao
    private String ordem;
}
