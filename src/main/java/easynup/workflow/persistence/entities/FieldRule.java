package easynup.workflow.persistence.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;
import java.util.stream.Stream;

// Defines how the field behaves in a given status.
// By default, the field is either editable or required based on its configuration.
// The field rule provides a more specific configuration based on the entity's status.

@Getter
@AllArgsConstructor
public enum FieldRule {

    READONLY (1, "Read-only"),
    REQUIRED (2, "Required");

    private Integer id;
    private String descricao;

    public static Optional<FieldRule> getEnum(Integer id) {
        if (id == null)
            return Optional.empty();

        return Stream.of(values())
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }
}
