package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

// Represents a special permission of a field in a specific state within the workflow.

@Entity
@Getter
@Setter
public class FieldPermission extends BaseEntity {

    // Scope acts as a tenant discriminator, enabling logical data isolation.
    // While the scope column is not strictly required, it serves as a performance optimization.
    // Related tracker and status must belong to the same scope.
    private String scope;

    // Field permissions within the workflow are grouped by tracker, role and status.
    @ManyToOne(fetch = FetchType.LAZY)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    private Tracker tracker;

    @ManyToOne(fetch = FetchType.LAZY)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    private Field field;

    @Column(length = 2, nullable = false, columnDefinition = "permission")
    private Permission permission;
}
