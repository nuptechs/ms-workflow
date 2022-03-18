package com.empresa.arquetipoService.persistence.entity.job;

import com.cloudsupport.persistence.BaseGenericEntity;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Id;

/**
 * Representa uma instância de um Job.
 *
 * @author Bernardo Vergne Dias
 */
@Entity
@Getter
@Setter
public class JobInstance extends BaseGenericEntity {

    @Id
    private Long uid;

    private String jobName;
    private String jobParams;
    private Integer concurrency;
}
