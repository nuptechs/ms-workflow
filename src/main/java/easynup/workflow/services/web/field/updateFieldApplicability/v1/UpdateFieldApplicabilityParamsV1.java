package easynup.workflow.services.web.field.updateFieldApplicability.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

import java.util.List;

@Getter
@Setter
public class UpdateFieldApplicabilityParamsV1 {

    @Schema(description = "UID of the field.")
    @NotNull
    private Long fieldUid;

    @Schema(description = "Indicates whether the field applies to all the trackers of the scope.")
    private Boolean allTrackers;

    @Schema(description = "List (possibly empty) of trackers (UIDs) to which this field applies when not globally applicable.")
    @UniqueElements
    private List<@NotNull Long> trackersUid;
}
