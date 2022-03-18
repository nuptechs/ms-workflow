package com.empresa.arquetipoService.persistence.entity.job;

import com.cloudsupport.business.job.ExecutionStatus;
import com.cloudsupport.business.job.ExitStatus;
import com.cloudsupport.persistence.BaseGenericEntity;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import java.time.OffsetDateTime;

/**
 * Informações sobre a execução de uma instância de Job.
 *
 * @author Bernardo Vergne Dias
 */
@Entity
@Getter
@Setter
public class JobExecution extends BaseGenericEntity {

    @Id
    private Long uid;

    @ManyToOne(fetch = FetchType.LAZY)
    private JobInstance jobInstance;

    private ExecutionStatus executionStatus;
    private OffsetDateTime startDate;
    private OffsetDateTime stopRequestDate; // Exit status should equal to STOPPED or FAILED
    private OffsetDateTime terminationDate; // Exit status should equal to COMPLETED or FAILED

    private OffsetDateTime lastRepeatDate;
    private Long repeatCount;

    private ExitStatus exitStatus;
    private String exitMessage;
    private String errorDetails; // eg: stack trace
}
