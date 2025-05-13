package easynup.workflow.services.web.status.findStatuses.v1;

import easynup.workflow.services.web.status.findStatuses.v1.embedded.FindStatusesStatusV1;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindStatusInfosReturnV1 {

    private List<FindStatusesStatusV1> list;
}
