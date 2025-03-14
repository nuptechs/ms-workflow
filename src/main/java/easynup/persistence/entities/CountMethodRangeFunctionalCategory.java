package easynup.persistence.entities;

import java.math.BigDecimal;

import cloudsupport.persistence.BaseGenericEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class CountMethodRangeFunctionalCategory extends BaseGenericEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private Long minDataTypes;
    private Long maxDataTypes;
    private Long minRegisterTypes;
    private Long maxRegisterTypes;
    private BigDecimal pfQtd;

    @ManyToOne(fetch = FetchType.LAZY)
    private CountMethodRange countMethodRange;

    @ManyToOne(fetch = FetchType.LAZY)
    private FunctionalCategory functionalCategory;

}
