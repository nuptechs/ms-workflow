package easynup.workflow.services.web.field.findFields.v1;

import easynup.workflow.services.web.field.findFields.v1.embedded.FindFieldsFieldV1;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindFieldsReturnV1 {

    private List<FindFieldsFieldV1> list;
}
