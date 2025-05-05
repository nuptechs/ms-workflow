package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.Set;

// Represents the current state of a given tracker within the workflow.

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(name = "uk_status_scope_name_position", columnNames = "scope, name, position")})
@Getter
@Setter
public class Status extends BaseEntity {

    @Column(unique = true)
    private Long uid;

    // Scope serves as a tenant discriminator, enabling logical data isolation.
    // It can hold any value.
    // Common scopes include: "task", "project", "contract", "issue".
    // Statuses are governed by transition rules within the workflow.
    private String scope;

    private String name;
    private Integer position;

    // Indicates a "final" state
    private Boolean closed;

    // Applies to all trackers
    private Boolean allTrackers;

    // Applicability of the status for specific trackers.
    @OneToMany(mappedBy = "status")
    private Set<StatusApplicability> applicabilities;

    // Soft delete
    private String deletedBy;
    private OffsetDateTime deletedDate;
}
