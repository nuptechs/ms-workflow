package easynup.workflow.services.web.role.importRoles.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import cloudsupport.services.UidGenerator;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.services.common.AuditingComponent;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.ROLE_NAME_MUST_BE_UNIQUE;

@Service
public class ImportRolesServiceV1 extends BaseService {

    @Inject
    private AuditingComponent auditingComponent;

    @Transactional
    public ImportRolesReturnV1 handle(ImportRolesParamsV1 params) {

        // Standardize
        params.setNames(
                params.getNames().stream().map(String::trim).toList());

        // Check params
        this.validate(params);

        // List current imported roles
        List<Role> currentRoles = em().createQuery("""
                FROM Role 
                WHERE deletedBy IS NULL AND imported = true """,
                        Role.class) // JPQL
                .getResultList();

        // Map by name
        Map<String, Role> currRolesMap = currentRoles.stream()
                .collect(Collectors.toMap(
                        Role::getName,     // key
                        role -> role  // Value
                ));

        // Process each param value
        List<Role> insertedRoles = new ArrayList<>();
        List<Role> alreadyExistedRoles = new ArrayList<>();
        for (String receivedName : params.getNames()) {// Already exists
            Role existingRole = currRolesMap.get(receivedName);
            if (existingRole != null) {
                alreadyExistedRoles.add(existingRole);

                // On sync, update the date
                if (Boolean.TRUE.equals(params.getSync())) {
                    existingRole.setLastImportDate(OffsetDateTime.now());
                    existingRole.merge();
                }
            }

            // New role
            else {
                Role e = new Role();
                e.setUid(UidGenerator.nextLong());
                e.setName(receivedName);
                e.setImported(true);
                e.setLastImportDate(OffsetDateTime.now());
                e.persist();
                insertedRoles.add(e);
            }
        }

        // On sync, removes the old roles
        List<Role> deletedRoles = new ArrayList<>();
        if (Boolean.TRUE.equals(params.getSync())) {
            List<Role> oldRoles = new ArrayList<>(currentRoles);
            oldRoles.removeAll(insertedRoles);
            oldRoles.removeAll(alreadyExistedRoles);

            // Soft delete
            for (Role o : oldRoles) {
                o.setDeletedDate(OffsetDateTime.now());
                o.setDeletedBy(auditingComponent.getAuditor());
                o.merge();
                deletedRoles.add(o);
            }
        }

        // Build the report
        return ImportRolesReturnV1.builder()
                .inserted(map(insertedRoles))
                .alreadyExisted(map(alreadyExistedRoles))
                .deleted(map(deletedRoles))
                .build();
    }

    private List<ImportRolesReturnRoleV1> map(List<Role> roles) {
        if (roles.isEmpty())
            return null;

        return roles.stream().map(r -> ImportRolesReturnRoleV1.builder()
                        .uid(r.getUid())
                        .name(r.getName())
                        .build())
                .collect(Collectors.toUnmodifiableList());
    }

    private void validate(ImportRolesParamsV1 params) {

        // Name must be unique
        Long count = em().createQuery("""
                SELECT COUNT(1) FROM Role 
                WHERE name in (:names) AND deletedBy IS NULL AND imported = false """,
                        Long.class) // JPQL
                .setParameter("names", params.getNames())
                .getSingleResult();

        if (count > 0)
            throw new BusinessException(ROLE_NAME_MUST_BE_UNIQUE.name());
    }
}
