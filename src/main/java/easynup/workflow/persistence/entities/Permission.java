package easynup.workflow.persistence.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Optional;
import java.util.stream.Stream;

@Getter
@AllArgsConstructor
public enum Permission {

    READ_ONLY ("ro", "Read-only"),
    REQUIRED  ("rq", "Required");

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
