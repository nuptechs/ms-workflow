package easynup.workflow.services.web.status.findStatuses.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.services.web.status.findStatuses.v1.embedded.FindStatusesStatusV1;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FindStatusesServiceV1 extends BaseService {

    private static final String TEMPLATE = """
                FROM       Status
                WHERE      deletedDate IS NULL #scopeFilter#
                ORDER BY   scope ASC, position ASC
                """;

    /**
     * Handles the retrieval of all statuses that have not been soft deleted, ordered by scope and position.
     *
     * @param params Parameters for the status retrieval. Currently, no specific fields are defined.
     * @return An instance of {@code FindStatusesReturnV1} containing the list of statuses, each represented as
     *         {@code FindStatusesReturnStatusV1}.
     */
    @Transactional(readOnly = true)
    public FindStatusesReturnV1 handle(FindStatusesParamsV1 params) {

        // Filters
        String jpql = TEMPLATE.replace("#scopeFilter#",
                params.getScope() != null ? "AND scope = :scope" : "");

        // Bind
        TypedQuery<Status> query = em().createQuery(jpql, Status.class);
        if (params.getScope() != null) {
            query.setParameter("scope", params.getScope());
        }

        // Query
        List<Status> items = query.getResultList();

        // Convert
        return FindStatusesReturnV1.builder()
                .list(items
                        .stream()
                        .map(s -> FindStatusesStatusV1.builder()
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
