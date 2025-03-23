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
public class SnapPointSubCategory extends BaseEntity {

    private String name;
    private String description;
    private Boolean useContractPeriod;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;
    private OffsetDateTime deletedAt;

    // controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    @ManyToOne(fetch = FetchType.LAZY)
    private SnapPointCategory snapPointCategory;

    @OneToMany(mappedBy = "snapPointSubCategory")
    private Set<SnapPointRange> snapPointRanges;

    @OneToMany(mappedBy = "snapPointSubCategory")
    private Set<SnapPointAnalysisToSnapPointSubCategory> snapPointAnalysisToSnapPointSubCategories;

}
