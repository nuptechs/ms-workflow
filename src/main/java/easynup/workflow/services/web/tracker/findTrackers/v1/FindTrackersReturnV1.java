package easynup.workflow.services.web.tracker.findTrackers.v1;

import easynup.workflow.services.web.tracker.findTrackers.v1.embedded.FindTrackersTrackerV1;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindTrackersReturnV1 {

    private List<FindTrackersTrackerV1> list;
}
