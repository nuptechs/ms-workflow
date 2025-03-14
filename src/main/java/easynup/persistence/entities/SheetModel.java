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
public class SheetModel extends BaseEntity {

    private String modelName;
    private String analysisSheetName;
    private String analysisName;
    private String purpose;
    private String escope;
    private String analysisBoundary;
    private String prefix;
    private String countType;
    private String demand;
    private String demandNumber;
    private String metricsRoadmap;
    private String manual;
    private String countingGuide;
    private String analysisObservations;
    private String responsible;
    private String componentsSheetName;
    private String componentName;
    private String type;
    private String dataTypes;
    private String registerTypes;
    private String origin;
    private String maintenance;
    private String packageName;
    private String requirement;
    private String componentBoundary;
    private String operation;
    private String module;
    private String nonMensurableItem;
    private String componentObservations;
    private String factoryObservations;
    private String grossPf;
    private String netPf;

    @ManyToOne(fetch = FetchType.LAZY)
    private Contract contract;

}
