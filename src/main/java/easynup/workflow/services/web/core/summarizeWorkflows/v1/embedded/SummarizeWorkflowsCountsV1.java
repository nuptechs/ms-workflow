package easynup.workflow.services.web.core.summarizeWorkflows.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SummarizeWorkflowsCountsV1 {

    @Schema(description = "Total of fields.")
    private Integer fieldCount;

    @Schema(description = "Total of roles.")
    private Integer roleCount;

    @Schema(description = "Total of statuses.")
    private Integer statusCount;

    @Schema(description = "Total of trackers.")
    private Integer trackerCount;

    @Schema(description = "Total of field permissions customizations.")
    private Integer fieldPermissionCount;

    @Schema(description = "Total of status transitions configured.")
    private Integer statusTransitionCount;

    @Schema(description = "Total of soft-deleted fields, roles, trackers and statuses.")
    private Integer inactiveRecordCount;
}
