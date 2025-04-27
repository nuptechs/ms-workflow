package easynup.workflow.services.web.status.findStatuses.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Role;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class FindStatusesServiceV1 extends BaseService {

    public FindStatusesReturnV1 handle(FindStatusesParamsV1 params) {

        return FindStatusesReturnV1.builder()
                .list(
                        em().createQuery("" +
                                                " FROM Role               " +
                                                " WHERE deletedBy IS NULL " +
                                                " ORDER BY name ASC       ",
                                        Role.class)
                                .getResultList()
                                .stream()
                                .map(r -> FindStatusesReturnRoleV1.builder()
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
