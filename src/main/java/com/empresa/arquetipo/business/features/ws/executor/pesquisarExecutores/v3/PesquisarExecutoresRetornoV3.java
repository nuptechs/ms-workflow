package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v3;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresRetornoV3 {
    private Long total;
    private Integer de;
    private Integer qtd;
    private List<PesquisarExecutoresExecutorV3> lista;
}
