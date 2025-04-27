package easynup.workflow.services.web.tracker.findTrackers.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Tracker;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class FindTrackersServiceV1 extends BaseService {

    public FindTrackersReturnV1 handle(FindTrackersParamsV1 params) {

        return FindTrackersReturnV1.builder()
                .list(
                        em().createQuery("""
                                        FROM       Tracker
                                        JOIN FETCH Tracker.defaultStatus
                                        WHERE      deletedBy IS NULL
                                        ORDER BY   scope, name ASC
                                        """, Tracker.class)
                                .getResultList()
                                .stream()
                                .map(s -> FindTrackersReturnTrackerV1.builder()
                                        .uid(s.getUid())
                                        .scope(s.getScope())
                                        .name(s.getName())
                                        .position(s.getPosition())
                                        .defaultStatusUid(s.getDefaultStatus() != null ? s.getDefaultStatus().getUid() : null)
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .build();
    }
}
