package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class PfAnalysis extends BaseEntity {

    private String name;
    private String maintenance;
    private Integer qtdDataTypes;
    private Integer qtdRegisterTypes;
    private BigDecimal value;
    private BigDecimal rawValue;
    private BigDecimal deflatorsPercentageApplied;
    private BigDecimal contractedPhasesPercentageApplied;
    private BigDecimal totalDeflationPercentageApplied;
    private OffsetDateTime analyzedAt;
    private String origin;
    private String requirement;
    private String operation;
    private String observations;
    private String query;
    private OffsetDateTime deletedAt;

    @Column(name = "package")
    private String packageName;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    @ManyToOne
    private CountMethod countMethod;

    @ManyToOne
    private FunctionalCategory functionalCategory;

    @ManyToOne
    private AnalysisSummary analysisSummary;

    @OneToMany(mappedBy = "pfAnalysis")
    private Set<Tag> tags;

    @OneToMany(mappedBy = "pfAnalysis")
    private Set<DataType> dataTypes;

    @OneToMany(mappedBy = "pfAnalysis")
    private Set<RegisterType> registerTypes;

    @OneToMany(mappedBy = "pfAnalysis")
    private Set<PfAnalysisDeflator> pfAnalysisDeflators;

    @OneToMany(mappedBy = "pfAnalysis")
    private Set<PfAnalysisContractedPhase> pfAnalysisContractedPhases;

}
