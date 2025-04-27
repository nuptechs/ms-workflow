package easynup.workflow.services.web.role.findRoles.v1;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindRolesReturnV1 {

    List<FindRolesReturnRoleV1> list;
}
