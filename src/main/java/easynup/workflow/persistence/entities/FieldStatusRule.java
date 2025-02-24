package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

// Represents the configuration of a field within a workflow.

@Entity
@Getter
@Setter
public class FieldStatusRule extends BaseEntity {

    // Scope acts as a tenant discriminator, enabling logical data isolation.
    // All associated entities (such as role, tracker, status and field) must belong to the same scope.
    // While the scope column is not strictly required, it serves as a performance optimization.
    // TODO
    // private String scope;

    // Field rules within the workflow are grouped by tracker, role and status.
    @ManyToOne(fetch = FetchType.LAZY)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    private Tracker tracker;

    @ManyToOne(fetch = FetchType.LAZY)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    private Field field;

    // Possible values:
    // 1 (read-only): The field is restricted to read-only access.
    // 2 (required): The field value must not be null or empty.
    @Column(name = "fieldRule_id")
    private FieldRule rule;
}
