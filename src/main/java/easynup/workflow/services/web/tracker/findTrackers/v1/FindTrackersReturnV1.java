package easynup.workflow.services.web.tracker.findTrackers.v1;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindTrackersReturnV1 {

    List<FindTrackersReturnTrackerV1> list;
}
