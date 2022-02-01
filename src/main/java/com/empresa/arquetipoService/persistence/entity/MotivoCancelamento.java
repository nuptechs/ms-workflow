package com.empresa.arquetipoService.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum MotivoCancelamento {

    DUPLICIDADE   (1, "Duplicidade");

    private Integer    id;
    private String     descricao;

    public static MotivoCancelamento getEnum(Integer id) {
        if (id == null)
            return null;

        return Stream.of(values())
                .filter(i -> i.getId().equals(id))
                .findFirst()
                .orElseThrow(IllegalAccessError::new);
    }
}
