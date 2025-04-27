package easynup.workflow.services.web.role.importRoles.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ImportRolesParamsV1 {

    @Schema(description = "List of roles to be imported.")
    @NotEmpty
    private List<@NotBlank String> names;

    @Schema(description = "If set, previously imported roles that are not present in the current list will be deleted.")
    private Boolean sync = false;
}
