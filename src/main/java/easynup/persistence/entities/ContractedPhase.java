package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ContractedPhase extends BaseEntity {

    private String name;
    private String description;
    private BigDecimal percent;
    private String code;
    private OffsetDateTime deletedAt;
    private Boolean useContractPeriod;

    @Column(columnDefinition = "TEXT")
    private String query;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    // controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;

    @OneToMany(mappedBy = "contractedPhase")
    private Set<NonMensurableItemAnalysisContractedPhase> nonMensurableItemAnalysisContractedPhases;

    @OneToMany(mappedBy = "contractedPhase")
    private Set<SnapPointAnalysisContractedPhase> snapPointAnalysisContractedPhases;

    @OneToMany(mappedBy = "contractedPhase")
    private Set<PfAnalysisContractedPhase> pfAnalysisContractedPhases;

    @OneToMany(mappedBy = "contractedPhase")
    private Set<FixedPriceServiceItemAnalysisContractedPhase> fixedPriceServiceItemAnalysisContractedPhases;

    @OneToMany(mappedBy = "contractedPhase")
    private Set<ServiceClassAnalysisContractedPhase> serviceClassAnalysisContractedPhases;

}
