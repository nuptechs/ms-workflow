package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v3;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresParamsV3 {
    // Filtros
    private Integer tipoExecutorId;
    private String nome;

    // Paginacao
    private Integer de = 0;
    private Integer qtd = 5;

    // Ordenacao
    private String ordem = "+nome";
}
