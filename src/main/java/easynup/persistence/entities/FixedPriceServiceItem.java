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
public class FixedPriceServiceItem extends BaseEntity {

    private String name;
    private BigDecimal value;
    private String code;
    private String description;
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

    @OneToMany(mappedBy = "fixedPriceServiceItem")
    private Set<FixedPriceServiceItemAnalysisToFixedPriceServiceItem> fixedPriceServiceItemAnalysisToFixedPriceServiceItems;

}
