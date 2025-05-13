package easynup.workflow.services.web.status.updateStatusApplicability.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

import java.util.List;

@Getter
@Setter
public class UpdateStatusApplicabilityParamsV1 {

    @Schema(description = "UID of the status.")
    @NotNull
    private Long statusUid;

    @Schema(description = "Indicates whether the status applies to all the trackers of the scope.")
    private Boolean allTrackers;

    @Schema(description = "List (possibly empty) of tracker UIDs to which this status applies when not globally applicable.")
    @UniqueElements
    private List<@NotNull Long> trackersUid;
}
