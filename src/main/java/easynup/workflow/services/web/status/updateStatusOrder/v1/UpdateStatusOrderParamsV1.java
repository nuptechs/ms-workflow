package easynup.workflow.services.web.status.updateStatusOrder.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateStatusOrderParamsV1 {

    @Schema(description = "UID of the status.")
    @NotNull
    private Long uid;

    @Schema(description = "New position of the status in the list, starting from 1, within the same scope.")
    @Min(1)
    private Integer position;

}