package com.empresa.arquetipo.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum TipoExecutor {

    INTERNO   (1, "Empregado"),
    EXTERNO   (2, "Terceirizado");

    private Integer id;
    private String  descricao;

    public static Optional<TipoExecutor> getEnum(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        return Stream.of(values())
                .filter(tipoExecutor -> tipoExecutor.getId().equals(id))
                .findFirst();
    }
}
