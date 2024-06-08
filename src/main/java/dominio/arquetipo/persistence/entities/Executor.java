package dominio.arquetipo.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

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
