package easynup.workflow.services.web.core.updateStatusTransitions.v1.embedded;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.UniqueElements;

import java.util.List;

@Getter
@Builder
public class UpdateStatusTransitionsTransitionsV1 {

    @Schema(description = "UID of the current status.")
    @NotNull
    private Long fromStatus;

    @Schema(description = "UIDs of the possible next statuses.")
    @NotEmpty
    @UniqueElements
    private List<@NotNull Long> nextStatusUids;
}
