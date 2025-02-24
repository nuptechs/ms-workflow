package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

// Represents a "type" or "category" of a business entity. The tracker allows
// fine-grained control over transitions and field rules within the workflow.

@Entity
@Getter
@Setter
public class Tracker extends BaseEntity {

    @Column(unique = true)
    private Long uid;

    // Scope serves as a tenant discriminator, enabling logical data isolation.
    // It can hold any value.
    // Common scopes include: "task", "project", "contract", "issue".
    // Status transition rules within the workflow are grouped by tracker and role.
    private String scope;

    private String name;
    private Integer position;

    @ManyToOne(fetch = FetchType.LAZY)
    private Status defaultStatus;

    // Soft delete
    private String deletedBy;
    private OffsetDateTime deletedDate;
}
