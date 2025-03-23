package easynup.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import easynup.persistence.enums.EntityType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class CustomField extends BaseEntity {

    private String field;
    private String value;
    private Long entityId;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    @Column(name = "entity_type_id")
    private EntityType entityType;

}
