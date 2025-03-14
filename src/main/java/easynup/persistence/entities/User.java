package easynup.persistence.entities;

import java.util.Set;

import cloudsupport.persistence.BaseEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity(name = "app_user")
public class User extends BaseEntity {

    private String keycloakId;
    private String username;
    private String email;
    private String firstName;
    private String lastName;

    @OneToMany(mappedBy = "user")
    private Set<Company> companies;

    @OneToMany(mappedBy = "user")
    private Set<Project> projects;

    @OneToMany(mappedBy = "user")
    private Set<Contract> contracts;

    @OneToMany(mappedBy = "user")
    private Set<AnalysisSummary> analyzesSummaries;

    @OneToMany(mappedBy = "user")
    private Set<Module> modules;

}
