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
public class CountMethod extends BaseEntity {

    private String name;
    private String observations;
    private Boolean useRanges;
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

    @OneToMany(mappedBy = "countMethod")
    private Set<CountMethodRange> countMethodRanges;

    @OneToMany(mappedBy = "countMethod")
    private Set<CountMethodFunctionalCategory> countMethodFunctionalCategories;

}
