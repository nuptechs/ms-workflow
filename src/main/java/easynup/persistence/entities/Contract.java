package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import easynup.persistence.enums.ContractStatus;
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
public class Contract extends BaseEntity {

    private String number;
    private String biddingNumber;
    private OffsetDateTime deletedAt;
    private String name;
    private Long predictedPf;
    private Boolean useDeflators;
    private Boolean useContractedPhases;
    private Boolean useNonMensurableItems;
    private Boolean useServiceClasses;
    private Boolean useFixedPriceServiceItems;
    private Boolean useSnapPoints;
    private BigDecimal pfValue;
    private Long predictedSnapPoints;
    private Long predictedNonMensurableItems;
    private Long predictedServiceClasses;
    private Long predictedFixedPriceServiceItems;
    private Boolean blockPfAnalysisIfLimitExceeded;
    private Boolean blockSnapPointAnalysisIfLimitExceeded;
    private Boolean blockServiceClassAnalysisIfLimitExceeded;
    private Boolean blockNonMensurableItemAnalysisIfLimitExceeded;
    private Boolean blockFixedPriceServiceItemAnalysisIfLimitExceeded;

    // Controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    // Controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    @Column(columnDefinition = "TEXT")
    private String query;

    @Column(name = "contract_status_id")
    private ContractStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    private Project project;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @OneToMany(mappedBy = "contract")
    private Set<ContractedPhase> contractedPhases;

    @OneToMany(mappedBy = "contract")
    private Set<AnalysisSummary> analyzesSummaries;

    @OneToMany(mappedBy = "contract")
    private Set<Deflator> deflators;

    @OneToMany(mappedBy = "contract")
    private Set<NonMensurableItem> nonMensurableItems;

    @OneToMany(mappedBy = "contract")
    private Set<ServiceClass> serviceClasses;

    @OneToMany(mappedBy = "contract")
    private Set<FixedPriceServiceItem> fixedPriceServiceItems;

    @OneToMany(mappedBy = "contract")
    private Set<SheetModel> sheetModels;

    @OneToMany(mappedBy = "contract")
    private Set<SnapPointCategory> snapPointCategories;

    @OneToMany(mappedBy = "contract")
    private Set<CountMethod> countMethods;

    @OneToMany(mappedBy = "contract")
    private Set<FunctionalType> functionalTypes;

    @OneToMany(mappedBy = "contract")
    private Set<FunctionalCategory> functionalCategories;

}
