package easynup.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Technology extends BaseEntity {

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    private Project project;
}
