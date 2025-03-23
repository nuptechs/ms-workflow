package easynup.persistence.entities;

import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class AnalysisSummary extends BaseEntity {

    private String name;
    private String purpose;
    private String escope;
    private String code;
    private String demand;
    private String manual;
    private String observations;
    private String responsible;
    private String boundary;
    private String countingGuide;
    private String demandNumber;
    private String metricsRoadmap;
    private OffsetDateTime deletedAt;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    // controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    @Column(columnDefinition = "TEXT")
    private String query;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @OneToMany(mappedBy = "analysisSummary")
    private Set<SnapPointAnalysis> snapPointAnalyzes;

    @OneToMany(mappedBy = "analysisSummary")
    private Set<NonMensurableItemAnalysis> nonMensurableItemAnalysis;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "analysis_summary_module", joinColumns = @JoinColumn(name = "analysis_summary_id"), inverseJoinColumns = @JoinColumn(name = "module_id"))
    private Set<Module> modules;

}
