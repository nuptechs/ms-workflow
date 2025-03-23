package easynup.persistence.entities;

import java.time.OffsetDateTime;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class SnapPointCategory extends BaseEntity {

    private String name;
    private String description;
    private OffsetDateTime deletedAt;
    private Boolean useContractPeriod;

    // controle de vigência
    private OffsetDateTime initAt;
    private OffsetDateTime finishAt;

    // controle de versão
    private Long version;
    private String trackId;
    private Boolean isCurrent;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;

}
