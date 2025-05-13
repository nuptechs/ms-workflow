package easynup.workflow.services.web.field.updateFieldVisibility.v1;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.UniqueElements;

import java.util.List;

@Getter
@Setter
public class UpdateFieldVisibilityParamsV1 {

    @Schema(description = "UID of the field.")
    @NotNull
    private Long fieldUid;

    @Schema(description = "Indicates whether the field is visible to all the roles.")
    private Boolean allRoles;

    @Schema(description = "List (possibly empty) of roles (UIDs) to which this field is visible when not globally visible.")
    @UniqueElements
    private List<@NotNull Long> rolesUid;
}
