package com.empresa.arquetipoService.business.features.ws.atendimento.executor.pesquisarExecutores.v2;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class RetornoV2 {
    private List<RetornoExecutorV2> executores;
}
