package easynup.workflow.services.web.tracker.findTrackers.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.web.tracker.findTrackers.v1.embedded.FindTrackersTrackerV1;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FindTrackersServiceV1 extends BaseService {

    private static final String TEMPLATE = """
                FROM            Tracker
                LEFT JOIN FETCH Tracker.defaultStatus
                WHERE           deletedDate IS NULL #scopeFilter#
                ORDER BY        scope ASC, position ASC
                """;

    /**
     * Handles the operation to retrieve a list of active trackers that have not been soft-deleted.
     * The trackers are ordered by their scope and position.
     *
     * @param params the parameters for finding trackers (currently not populated with any specific criteria)
     * @return an instance of {@code FindTrackersReturnV1}, containing a list of tracker data represented by
     *         {@code FindTrackersReturnTrackerV1}.
     */
    @Transactional(readOnly = true)
    public FindTrackersReturnV1 handle(FindTrackersParamsV1 params) {

        // Filters
        String jpql = TEMPLATE.replace("#scopeFilter#",
                params.getScope() != null ? "AND scope = :scope" : "");

        // Bind
        TypedQuery<Tracker> query = em().createQuery(jpql, Tracker.class);
        if (params.getScope() != null) {
            query.setParameter("scope", params.getScope());
        }

        // Query
        List<Tracker> items = query.getResultList();

        // Convert
        return FindTrackersReturnV1.builder()
                .list(items
                        .stream()
                        .map(t -> FindTrackersTrackerV1.builder()
                                .uid(t.getUid())
                                .scope(t.getScope())
                                .name(t.getName())
                                .position(t.getPosition())
                                .defaultStatusUid(t.getDefaultStatus() != null ? t.getDefaultStatus().getUid() : null)
                                .build()
                        )
                        .collect(Collectors.toList())
                )
                .build();
    }
}
