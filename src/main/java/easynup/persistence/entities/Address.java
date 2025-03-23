package easynup.persistence.entities;

import java.time.OffsetDateTime;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Address extends BaseEntity {

    private String name;
    private String publicPlace;
    private String zipCode;
    private String number;
    private String city;
    private String state;
    private String referencePoint;
    private OffsetDateTime deletedAt;
    private String complement;
    private String neighborhood;

    @ManyToOne(fetch = FetchType.LAZY)
    private Company company;

}
