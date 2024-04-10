package dominio.arquetipo.persistence.entities.jobs;

import cloudsupport.services.jobs.ExecutionStatus;
import cloudsupport.services.jobs.ExitStatus;
import cloudsupport.persistence.BaseGenericEntity;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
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

    @Lob
    private String errorDetails; // eg: stack trace
}
