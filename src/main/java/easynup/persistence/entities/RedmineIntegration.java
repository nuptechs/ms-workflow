package easynup.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@Entity
public class RedmineIntegration extends BaseEntity {

    private String url;
    private String apiKey;
    private Integer statusId;
    private Integer assignedToId;
    private Integer trackerId;
    private Integer priorityId;
    private Integer authorId;
    private Integer fixedVersionId;
    private Integer categoryId;
    private String subject;
    private OffsetDateTime createdOn;
    private OffsetDateTime dueDate;
    private Integer watcherId;
    private String sort;

    @Column(name = "contract_id")
    private Long contractId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "contract_id", insertable = false, updatable = false)
    private Contract contract;

}
