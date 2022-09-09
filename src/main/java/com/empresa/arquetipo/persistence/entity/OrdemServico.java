package com.empresa.arquetipo.persistence.entity;

import com.cloudsupport.persistence.BaseEntity;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Getter
@Setter
public class OrdemServico extends BaseEntity {

    @Column(unique = true)
    private String                  protocolo;

    private String                  descricao;
    private String                  email;

    private OffsetDateTime          dataAbertura;
    private OffsetDateTime          dataEncaminhamento;
    private OffsetDateTime          dataExecucao;
    private OffsetDateTime          dataCancelamento;
    private OffsetDateTime          dataAteste;
    private OffsetDateTime          dataGlosa;

    private String                  observacaoEncaminhamento;
    private String                  observacaoGlosa;
    private String                  observacaoAteste;

    @ManyToOne(fetch = FetchType.LAZY)
    private Executor                executor;

    @Column(name="motivoCancelamento_id")
    private MotivoCancelamento      motivoCancelamento;

    @Column(name="situacaoOrdemServico_id")
    private SituacaoOrdemServico    situacaoOrdemServico;

    @Transient
    public boolean isFechada()
    {
        switch (situacaoOrdemServico){
            case ABERTA:
            case EM_ANDAMENTO:
            case EXECUTADA:
                return false;
            case GLOSADA:
            case ATESTADA:
            case CANCELADA:
                return true;
            default:
                throw new RuntimeException("A situacaoOrdemServico "+situacaoOrdemServico+" não foi mapeada.");
        }
    }
}
