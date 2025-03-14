package easynup.persistence.entities;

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
public class FixedPriceServiceItemAnalysisToFixedPriceServiceItem extends BaseGenericEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private FixedPriceServiceItemAnalysis fixedPriceServiceItemAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    private FixedPriceServiceItem fixedPriceServiceItem;

}
