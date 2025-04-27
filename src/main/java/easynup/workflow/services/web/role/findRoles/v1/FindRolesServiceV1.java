package easynup.workflow.services.web.role.findRoles.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Role;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class FindRolesServiceV1 extends BaseService {

    /**
     * Handles the retrieval of roles that are not marked as deleted, ordered by their names in ascending order.
     * The roles are returned as a list of {@link FindRolesReturnRoleV1} objects.
     *
     * @param params An instance of {@link FindRolesParamsV1}, which currently contains no parameters.
     * @return An instance of {@link FindRolesReturnV1}, containing the list of roles with relevant metadata.
     */
    public FindRolesReturnV1 handle(FindRolesParamsV1 params) {

        return FindRolesReturnV1.builder()
                .list(
                        em().createQuery("" +
                                                " FROM Role               " +
                                                " WHERE deletedBy IS NULL " +
                                                " ORDER BY name ASC       ",
                                        Role.class)
                                .getResultList()
                                .stream()
                                .map(r -> FindRolesReturnRoleV1.builder()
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
