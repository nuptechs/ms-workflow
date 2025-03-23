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
public class ServiceClassAnalysis extends BaseEntity {

    private String name;
    private BigDecimal rawValue;
    private BigDecimal value;
    private BigDecimal deflatorsPercentageApplied;
    private BigDecimal contractedPhasesPercentageApplied;
    private BigDecimal totalDeflationPercentageApplied;
    private OffsetDateTime analyzedAt;
    private OffsetDateTime deletedAt;

    @Column(name = "measurement_unit_id")
    private MeasurementUnit measurementUnit;

    @Column(columnDefinition = "TEXT")
    private String query;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    @ManyToOne(fetch = FetchType.LAZY)
    private AnalysisSummary analysisSummary;

    // Relação 1:1
    @ManyToOne(fetch = FetchType.LAZY)
    private ServiceClass serviceClass;

    @OneToMany(mappedBy = "serviceClassAnalysis")
    private Set<Tag> tags;

    @OneToMany(mappedBy = "serviceClassAnalysis")
    private Set<ServiceClassAnalysisDeflator> serviceClassAnalysisDeflators;

    @OneToMany(mappedBy = "serviceClassAnalysis")
    private Set<ServiceClassAnalysisContractedPhase> serviceClassAnalysisContractedPhases;

    @OneToMany(mappedBy = "serviceClassAnalysis")
    private Set<ServiceClassAnalysisToServiceItem> serviceClassAnalysisToServiceItems;

}
