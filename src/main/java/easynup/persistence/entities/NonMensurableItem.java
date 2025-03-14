package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import easynup.persistence.enums.MeasurementUnit;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class NonMensurableItem extends BaseEntity {

    private String description;
    private BigDecimal value;
    private String code;
    private String name;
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

    @Column(name = "measurement_unit_id")
    private MeasurementUnit measurementUnit;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;

    @OneToMany(mappedBy = "nonMensurableItem")
    private Set<NonMensurableItemAnalysisToNonMensurableItem> nonMensurableItemAnalysisToNonMensurableItems;

}
