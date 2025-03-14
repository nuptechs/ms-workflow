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
public class NonMensurableItemAnalysisToNonMensurableItem extends BaseGenericEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private NonMensurableItemAnalysis nonMensurableItemAnalysis;

    @ManyToOne(fetch = FetchType.LAZY)
    private NonMensurableItem nonMensurableItem;

}
