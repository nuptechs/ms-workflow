package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

// Represents a possible status transition in a workflow.

@Entity
@Getter
@Setter
public class StatusTransition extends BaseEntity {

    // Scope acts as a tenant discriminator, enabling logical data isolation.
    // All associated entities (such as role, tracker and status) must belong to the same scope.
    // While the scope column is not strictly required, it serves as a performance optimization.
    // TODO
    // private String scope;

    // Status transitions within the workflow are grouped by tracker and role.
    @ManyToOne(fetch = FetchType.LAZY)
    private Role role;

    @ManyToOne(fetch = FetchType.LAZY)
    private Tracker tracker;

    @ManyToOne(fetch = FetchType.LAZY)
    private Status currentStatus;

    @ManyToOne(fetch = FetchType.LAZY)
    private Status nextStatus;
}
