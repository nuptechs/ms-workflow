package easynup.persistence.entities;

import java.time.OffsetDateTime;
import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Company extends BaseEntity {

    private String socialName;
    private String socialCode;
    private OffsetDateTime deletedAt;
    private String attorneyCpf;
    private String attorneyName;
    private String attorneyRg;
    private String representative;
    private String representativeCi;
    private String representativeCpf;
    private String representativeRg;
    private String socialObject;
    private String stateRegistration;

    @Column(columnDefinition = "TEXT")
    private String query;

    @ManyToOne(fetch = FetchType.LAZY)
    private User user;

    @OneToMany(mappedBy = "company")
    private Set<Address> addresses;

    @OneToMany(mappedBy = "company")
    private Set<Project> projects;

}
