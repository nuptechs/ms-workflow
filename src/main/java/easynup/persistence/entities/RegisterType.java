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
public class RegisterType extends BaseEntity {

    private String value;

    @ManyToOne(fetch = FetchType.LAZY)
    private PfAnalysis pfAnalysis;

}
