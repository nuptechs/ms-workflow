package easynup.workflow.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

// Represents a field (attribute) of a specific business entity type or scope (e.g., "task", "project",
// "contract", "issue"). The field can be either build-in (part of the application's data model) or
// custom (user-defined).

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(name = "uk_field_scope_name_position", columnNames = "scope, name, position")})
@Getter
@Setter
public class Field extends BaseEntity {

    @Column(unique = true)
    private Long uid;

    // Scope serves as a tenant discriminator, enabling logical data isolation.
    // It can hold any value.
    // Common scopes include: "task", "project", "contract", "issue".
    // The scope indicates the entity type to which the field belongs.
    // Fields are managed by field permissions within the workflow.
    private String scope;

    private String name;
    private Integer position;

    // TODO voltar para redmine?
    // private Boolean required;

    // Default field permission
    @Column(length = 2, nullable = false, columnDefinition = "permission")
    private Permission permission;

    // Indicates whether the UI can offer this field in search forms
    private Boolean filter;

    // Indicates whether this field can be indexed
    private Boolean searchable;

    // Applies to all roles / trackers
    private Boolean allRoles;
    private Boolean allTrackers;

    // Client applications will define the meaning of this attribute.
    //
    // Suggested use:
    //
    // JSON {
    //     "type": string,
    //     "min": number,
    //     "max": number,
    //     "regexp": string,
    //     "enumeration": [string],
    //     "defaultValue": string | number | boolean,
    //     "multiple": boolean,
    //     "precision": number,
    //     "scale": number,
    //     "editStyle": string
    // }
    //
    // type                 | min and max                  | regexp     | enumeration      | multiple      | editStyle
    // ---------------------|------------------------------| -----------|------------------|---------------|---------------------------------
    // 'bool'               |                              |            |                  |               | 'combo', 'checkbox' or 'radio'
    // 'string' or 'text'   | means character count limits | validation |                  |               | 'plain', 'markdown'
    // 'list'               |                              |            | array of strings | true or false | 'combo', 'expanded'
    // 'date' or 'datetime' | range in unix epoch (sec)    |            |                  |               |
    // 'int' or 'decimal    | holds value limits           |            |                  |               |
    private String format;

    // Built-in fields can not be removed via API.
    private Boolean builtIn;

    private String description;

    // Soft delete
    private String deletedBy;
    private OffsetDateTime deletedDate;
}
