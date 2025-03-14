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
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Module extends BaseEntity {

    private String name;
    private String reference;
    private String code;
    private OffsetDateTime deletedAt;

    @Column(columnDefinition = "TEXT")
    private String query;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "analysis_summary_module", joinColumns = @JoinColumn(name = "analysis_summary_id"), inverseJoinColumns = @JoinColumn(name = "module_id"))
    private Set<AnalysisSummary> analyzesSummaries;

}
