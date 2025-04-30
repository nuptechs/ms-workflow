package easynup.workflow.services.web.role.findRoles.v1;

import easynup.workflow.services.web.role.findRoles.v1.embedded.FindRolesRoleV1;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class FindRolesReturnV1 {

    private List<FindRolesRoleV1> list;
}
