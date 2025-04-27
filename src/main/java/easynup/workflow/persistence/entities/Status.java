package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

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

    // Applies for all trackers
    private Boolean allTrackers;

    // Soft delete
    private String deletedBy;
    private OffsetDateTime deletedDate;
}
