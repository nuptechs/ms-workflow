package easynup.workflow.services.web.status.findStatuses.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Status;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class FindStatusesServiceV1 extends BaseService {

    /**
     * Handles the retrieval of all statuses that have not been soft deleted, ordered by scope and name.
     *
     * @param params Parameters for the status retrieval. Currently, no specific fields are defined.
     * @return An instance of {@code FindStatusesReturnV1} containing the list of statuses, each represented as
     *         {@code FindStatusesReturnStatusV1}.
     */
    public FindStatusesReturnV1 handle(FindStatusesParamsV1 params) {

        return FindStatusesReturnV1.builder()
                .list(
                        em().createQuery("""
                                        FROM     Status
                                        WHERE    deletedBy IS NULL
                                        ORDER BY scope, name ASC
                                        """, Status.class)
                                .getResultList()
                                .stream()
                                .map(s -> FindStatusesReturnStatusV1.builder()
                                        .uid(s.getUid())
                                        .scope(s.getScope())
                                        .name(s.getName())
                                        .position(s.getPosition())
                                        .closed(s.getClosed())
                                        .allTrackers(s.getAllTrackers())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .build();
    }
}
