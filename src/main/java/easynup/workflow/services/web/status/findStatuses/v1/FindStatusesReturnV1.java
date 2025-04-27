package easynup.workflow.services.web.status.findStatuses.v1;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindStatusesReturnV1 {

    List<FindStatusesReturnStatusV1> list;
}
