package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import easynup.persistence.enums.MeasurementUnit;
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
public class FixedPriceServiceItemAnalysis extends BaseEntity {

    private String name;
    private BigDecimal rawValue;
    private BigDecimal value;
    private BigDecimal deflatorsPercentageApplied;
    private BigDecimal contractedPhasesPercentageApplied;
    private BigDecimal totalDeflationPercentageApplied;
    private OffsetDateTime analyzedAt;
    private OffsetDateTime deletedAt;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    @Column(name = "measurement_unit_id")
    private MeasurementUnit measurementUnitId;

    @Column(columnDefinition = "TEXT")
    private String query;

    @ManyToOne(fetch = FetchType.LAZY)
    private AnalysisSummary analysisSummary;

    @OneToMany(mappedBy = "fixedPriceServiceItemAnalysis")
    private Set<Tag> tags;

    @OneToMany(mappedBy = "fixedPriceServiceItemAnalysis")
    private Set<FixedPriceServiceItemAnalysisDeflator> fixedPriceServiceItemAnalysisDeflators;

    @OneToMany(mappedBy = "fixedPriceServiceItemAnalysis")
    private Set<FixedPriceServiceItemAnalysisContractedPhase> fixedPriceServiceItemAnalysisContractedPhases;

    @OneToMany(mappedBy = "fixedPriceServiceItemAnalysis")
    private Set<FixedPriceServiceItemAnalysisToFixedPriceServiceItem> fixedPriceServiceItemAnalysisToFixedPriceServiceItems;

}
