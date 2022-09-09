package com.empresa.arquetipo.business.features.ws.executor.pesquisarExecutores.v1;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PesquisarExecutoresRetornoV1 {
    private List<PesquisarExecutoresExecutorV1> lista;
}
