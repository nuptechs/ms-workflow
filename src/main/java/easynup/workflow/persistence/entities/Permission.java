package easynup.workflow.persistence.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum Permission {

    // TODO voltar modo redmine? no caso, EDITABLE sai

    // Indicates that the field value may be modified by the user.
    EDITABLE  ("ed", "Editable"),

    // Indicates that the field value is mandatory (must not be null or blank).
    REQUIRED  ("rq", "Required"),

    // Indicates that the field value cannot be modified by the user.
    READ_ONLY ("ro", "Read-only");

    private String id;
    private String description;

    public static Optional<Permission> getEnum(String id) {
        if (id == null)
            return Optional.empty();

        return Stream.of(values())
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }
}
