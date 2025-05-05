package easynup.workflow.services.web.core.findFieldPermissions.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.FieldPermission;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.Tracker;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class FindFieldPermissionsServiceV1 extends BaseService {

    @Transactional(readOnly = true)
    public FindFieldPermissionsReturnV1 handle(FindFieldPermissionsParamsV1 params) {

        // Find the role
        Role role;
        if (params.getRoleUid() != null) {
            role = findByUid(Role.class, params.getRoleUid())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else if (StringUtils.isNotBlank(params.getRoleName())) {
            role = findByAttr(Role.class, "name", params.getRoleName().trim())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else {
            throw new BusinessException(ROLE_NAME_OR_UID_REQUIRED.name());
        }

        // Validate the role
        if (role.getDeletedDate() != null)
            throw new BusinessException(ROLE_NOT_FOUND.name());

        // Find the tracker
        Tracker tracker = findByUid(Tracker.class, params.getTrackerUid())
                .orElseThrow(() -> new BusinessException(TRACKER_NOT_FOUND.name()));

        // Validate the tracker
        if (tracker.getDeletedDate() != null)
            throw new BusinessException(TRACKER_NOT_FOUND.name());

        // Find available statuses (according to applicability configurations)
        List<Status> availableStatuses = em().createQuery("""
                                        FROM      Status status
                                        LEFT JOIN status.applicabilities applicability
                                        WHERE     status.scope = :scope
                                                  AND (status.allTrackers = :allTrackers
                                                       OR
                                                       applicability.tracker = :tracker
                                                      )
                                        ORDER BY  status.position ASC
                                        """, Status.class)
                .setParameter("scope", tracker.getScope())
                .setParameter("allTrackers", true)
                .setParameter("tracker", tracker)
                .getResultList();


        // Find available fields (according to applicability and visibility configurations)

        // Find customized field permissions
        List<FieldPermission> fieldPermissions = em().createQuery("""
                                        FROM     FieldPermission
                                        WHERE    scope = :scope
                                                 AND role = :role
                                                 AND tracker = :tracker
                                        ORDER BY field.position ASC, status.position ASC
                                        """, FieldPermission.class)
                .setParameter("scope", tracker.getScope())
                .setParameter("role", role)
                .setParameter("tracker", tracker)
                .getResultList();

        // TODO continuar

        /*

    @Schema(description = "List of fields (according to visibility and applicability configurations).")
    private List<FindFieldPermissionsFieldV1> availableFields;

    @Schema(description = "List of statues (according to applicability configurations).")
    private List<FindFieldPermissionsStatusV1> availableStatuses;

    @Schema(description = "List of supported permissions.")
    @Builder.Default
    private List<FindFieldPermissionsPermissionV1> availablePermissions = List.of(
            new FindFieldPermissionsPermissionV1("ed", "Editable"), // Default permission (not persisted in the database)
            new FindFieldPermissionsPermissionV1(Permission.REQUIRED),
            new FindFieldPermissionsPermissionV1(Permission.READ_ONLY)
    );


    @Schema(description = "Field permissions for each status–field combination.")
    private List<FindFieldPermissionsFieldPermissionV1> fieldPermissions;
         */

        return FindFieldPermissionsReturnV1.builder()
                .scope(tracker.getScope())
                .trackerUid(tracker.getUid())
                .roleUid(role.getUid())


                .build();
    }
}
