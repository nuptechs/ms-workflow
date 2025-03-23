package easynup.persistence.entities;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import easynup.persistence.enums.MeasurementUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class ServiceItem extends BaseEntity {

    private String name;
    private String code;
    private BigDecimal value;
    private String description;
    private String deliverableName;
    private String deliverableCode;
    private String deliverableDescription;
    private OffsetDateTime deletedAt;
    private Boolean useContractPeriod;

    @Column(columnDefinition = "TEXT")
    private String query;

    @Column(name = "measurement_unit_id")
    private MeasurementUnit measurementUnit;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    // controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    @ManyToOne
    private ServiceClass serviceClass;

    @OneToMany(mappedBy = "serviceItem")
    private Set<ServiceClassAnalysisToServiceItem> serviceClassAnalysisToServiceItems;

}
