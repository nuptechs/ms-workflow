package dominio.arquetipo.persistence.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum MotivoCancelamento {

    DUPLICIDADE   (1, "Duplicidade"),
    DESISTENCIA   (2, "Desistência do cliente"),
    RECURSOS      (3, "Indisponibilidade de recursos"),
    REQUISITOS    (4, "Alteração de requisitos");

    private Integer    id;
    private String     descricao;

    public static Optional<MotivoCancelamento> getEnum(Integer id) {
        if (id == null)
            return Optional.empty();

        return Stream.of(values())
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }
}
