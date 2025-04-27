package easynup.workflow.services.web.role.findRoles.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Role;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class FindRolesServiceV1 extends BaseService {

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
