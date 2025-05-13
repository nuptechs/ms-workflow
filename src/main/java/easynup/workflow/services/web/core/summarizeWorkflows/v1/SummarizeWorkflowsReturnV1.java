package easynup.workflow.services.web.core.summarizeWorkflows.v1;

import easynup.workflow.services.web.core.summarizeWorkflows.v1.embedded.SummarizeWorkflowsCountsV1;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class SummarizeWorkflowsReturnV1 {

    @Schema(description = "List of existing scopes.")
    private List<String> scopes;

    @Schema(description = "Count of configuration records.")
    private SummarizeWorkflowsCountsV1 counts;
}
