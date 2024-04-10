package dominio.arquetipo.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import javax.persistence.Entity;
import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
public class Executor extends BaseEntity {

    @Column(unique = true)
    private Long              uid;

    private String            nome;
    private OffsetDateTime    dataInativacao;

    @Column(name = "tipoExecutor_id")
    private TipoExecutor tipoExecutor;
}
