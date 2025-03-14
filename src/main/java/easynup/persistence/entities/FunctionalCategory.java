package easynup.persistence.entities;

import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class FunctionalCategory extends BaseEntity {

    private String name;
    private String code;
    private String observations;
    private OffsetDateTime deletedAt;
    private Boolean useContractPeriod;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    // controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;

    // Relação 1:1
    @ManyToOne(fetch = FetchType.LAZY)
    private FunctionalType functionalType;

    @OneToMany(mappedBy = "functionalCategory")
    private Set<CountMethodRangeFunctionalCategory> countMethodRangeFunctionalCategories;

    @OneToMany(mappedBy = "functionalCategory")
    private Set<CountMethodFunctionalCategory> countMethodFunctionalCategories;

}
