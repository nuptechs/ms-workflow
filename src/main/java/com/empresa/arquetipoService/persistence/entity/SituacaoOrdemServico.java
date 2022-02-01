package com.empresa.arquetipoService.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum SituacaoOrdemServico {

    ABERTA       (1, "Aberta"),
    EM_ANDAMENTO (2, "Em Andamento"),
    EXECUTADA    (3, "Executada"),
    CANCELADA    (4, "Cancelada"),
    ATESTADA     (5, "Atestada"),
    GLOSADA      (6, "Glosada");

    private Integer    id;
    private String     descricao;

    public static SituacaoOrdemServico getEnum(Integer id) {
        if (id == null)
            return null;

        return Stream.of(values())
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElseThrow(IllegalAccessError::new);
    }
}
