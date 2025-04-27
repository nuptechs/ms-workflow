package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

// Represents an access level assigned to a user or group of users. Roles allow
// fine-grained control over transitions and field rules within the workflow.

@Entity
@Getter
@Setter
public class Role extends BaseEntity {

    @Column(unique = true)
    private Long uid;

    // If the role is imported (not managed by this service), the role name
    // serves as a key, and the internal UID may be irrelevant
    @Column(unique = true)
    private String name;

    // Indicates whether this role is managed externally to this service
    private Boolean imported;

    // Date of the first insertion or the last synchronization
    private OffsetDateTime lastImportDate;

    // Soft delete
    private String deletedBy;
    private OffsetDateTime deletedDate;
}
