package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v2;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresRetornoV2 {
    private Long total;
    private Integer de;
    private Integer qtd;
    private List<PesquisarExecutoresExecutorV2> lista;
}
