package easynup.workflow.services.web.field.findFieldVisibility.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FindFieldVisibilityParamsV1 {

    @Schema(description = "UID of the field.")
    @NotNull
    private Long uid;
}
