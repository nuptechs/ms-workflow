package easynup.persistence.entities;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Tag extends BaseEntity {

    private String text;
    private String color;
    private String textColor;

    @ManyToOne(fetch = FetchType.LAZY)
    private SnapPointAnalysis snapPointAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    private NonMensurableItemAnalysis nonMensurableItemAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    private PfAnalysis pfAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    private FixedPriceServiceItemAnalysis fixedPriceServiceItemAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    private ServiceClassAnalysis serviceClassAnalysis;

}
