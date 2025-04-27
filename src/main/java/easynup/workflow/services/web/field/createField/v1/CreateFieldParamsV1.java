package easynup.workflow.services.web.field.createField.v1;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateFieldParamsV1 {

    @NotBlank
    private String name;

    @Positive
    private Integer position;
}
