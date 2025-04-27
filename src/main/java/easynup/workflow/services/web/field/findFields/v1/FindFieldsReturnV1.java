package easynup.workflow.services.web.field.findFields.v1;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindFieldsReturnV1 {

    List<FindFieldsReturnFieldV1> list;
}
