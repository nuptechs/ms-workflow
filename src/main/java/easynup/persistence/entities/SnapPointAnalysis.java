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
public class SnapPointAnalysis extends BaseEntity {

    private String name;
    private Long qtd;
    private BigDecimal rawValue;
    private BigDecimal value;
    private BigDecimal deflatorsPercentageApplied;
    private BigDecimal contractedPhasesPercentageApplied;
    private BigDecimal totalDeflationPercentageApplied;
    private OffsetDateTime analyzedAt;
    private OffsetDateTime deletedAt;

    @Column(columnDefinition = "TEXT")
    private String query;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    @ManyToOne(fetch = FetchType.LAZY)
    private AnalysisSummary analysisSummary;

    @OneToMany(mappedBy = "snapPointAnalysis")
    private Set<Tag> tags;

    @OneToMany(mappedBy = "snapPointAnalysis")
    private Set<SnapPointAnalysisDeflator> snapPointAnalysisDeflators;

    @OneToMany(mappedBy = "snapPointAnalysis")
    private Set<SnapPointAnalysisContractedPhase> snapPointAnalysisContractedPhases;

    @OneToMany(mappedBy = "snapPointAnalysis")
    private Set<SnapPointAnalysisToSnapPointSubCategory> snapPointAnalysisToSnapPointSubCategories;

}
