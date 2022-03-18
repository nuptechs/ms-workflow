package com.empresa.arquetipoService.persistence.entity.job;

import com.cloudsupport.persistence.BaseGenericEntity;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

/**
 * Representa uma parâmetro de uma instância de um Job.
 *
 * @author Bernardo Vergne Dias
 */
@Entity
@Getter
@Setter
public class JobParam extends BaseGenericEntity {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private JobInstance jobInstance;

    private String key;
    private String value;
}
