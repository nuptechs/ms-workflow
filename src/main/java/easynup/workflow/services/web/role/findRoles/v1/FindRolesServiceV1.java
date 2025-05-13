package easynup.workflow.services.web.role.findRoles.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.services.web.role.findRoles.v1.embedded.FindRolesRoleV1;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class FindRolesServiceV1 extends BaseService {

    /**
     * Handles the retrieval of roles that are not marked as deleted, ordered by their names in ascending order.
     * The roles are returned as a list of {@link FindRolesRoleV1} objects.
     *
     * @param params An instance of {@link FindRolesParamsV1}, which currently contains no parameters.
     * @return An instance of {@link FindRolesReturnV1}, containing the list of roles with relevant metadata.
     */
    @Transactional(readOnly = true)
    public FindRolesReturnV1 handle(FindRolesParamsV1 params) {

        return FindRolesReturnV1.builder()
                .list(
                        em().createQuery("""
                                        FROM     Role
                                        WHERE    deletedDate IS NULL
                                        ORDER BY name ASC
                                        """, Role.class)
                                .getResultList()
                                .stream()
                                .map(r -> FindRolesRoleV1.builder()
                                        .uid(r.getUid())
                                        .name(r.getName())
                                        .imported(r.getImported())
                                        .lastImportDate(r.getLastImportDate())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .build();
    }
}
