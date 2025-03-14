package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import easynup.persistence.enums.ProjectStatus;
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
public class Project extends BaseEntity {

    private String name;
    private OffsetDateTime deletedAt;
    private String criticality;
    private String detailedPfs;
    private Long estimatedPfs;
    private BigDecimal projectDevelopmentCost;
    private String support;

    @Column(columnDefinition = "TEXT")
    private String query;

    @Column(name = "project_status_id")
    private ProjectStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;

    @OneToMany(mappedBy = "project")
    private Set<Contract> contracts;

    @OneToMany(mappedBy = "project")
    private Set<Platform> platforms;

    @OneToMany(mappedBy = "project")
    private Set<Technology> technologies;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

}
