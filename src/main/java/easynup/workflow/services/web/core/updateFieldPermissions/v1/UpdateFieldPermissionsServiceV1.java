package easynup.workflow.services.web.core.updateFieldPermissions.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.*;
import easynup.workflow.services.common.FieldPermissionComponent;
import easynup.workflow.services.common.WorkflowComponent;
import jakarta.inject.Inject;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateFieldPermissionsServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private FieldPermissionComponent fieldPermissionComponent;

    /**
     * Handles the update of field permissions for a tracker and role.
     *
     * This method retrieves the required tracker and role based on the provided parameters, determines the available statuses and fields,
     * calculates the desired field permission customizations, and synchronizes these with the database by adding new permissions or
     * removing outdated ones.
     *
     * @param params Parameters containing details about the tracker, role, and desired field permissions.
     *               Includes tracker UID, role UID or name, and a list of custom field permission definitions.
     */
    @Transactional
    public void handle(UpdateFieldPermissionsParamsV1 params) {

        // Find
        Tracker tracker = workflowComponent.findRequiredTracker(params.getTrackerUid());
        Role role = workflowComponent.findRequiredRole(params.getRoleUid(), params.getRoleName());
        List<Status> availableStatuses = workflowComponent.findAvailableStatuses(tracker);
        List<Field> availableFields = workflowComponent.findAvailableFields(tracker, role);
        List<FieldPermission> existingFieldPermissions = fieldPermissionComponent.findFieldPermissionsFetchFieldStatus(
                tracker, role, availableStatuses, availableFields);

        // Map available statuses by UID
        Map<Long, Status> availableStatusesByUid = availableStatuses.stream()
                .collect(Collectors.toMap(
                        Status::getUid,
                        Function.identity()
                ));

        // Map available fields by UID
        Map<Long, Field> availableFieldsByUid = availableFields.stream()
                .collect(Collectors.toMap(
                        Field::getUid,
                        Function.identity()
                ));

        // Prepares the list of desired customizations
        List<FieldPermission> desiredCustomizations = prepareDesiredCustomizations(
                params, availableStatusesByUid, availableFieldsByUid, tracker, role);

        // Filter entities to be deleted from database
        List<FieldPermission> toBeDeleted = existingFieldPermissions.stream()
                .filter(existing -> desiredCustomizations.stream()
                        .noneMatch(desired ->
                                Objects.equals(existing.getStatus(), desired.getStatus())
                                        && Objects.equals(existing.getField(), desired.getField())
                        ))
                .collect(Collectors.toList());

        // Filter entities to be inserted into to database
        List<FieldPermission> toBeInserted = desiredCustomizations.stream()
                .filter(desired -> existingFieldPermissions.stream()
                        .noneMatch(existing ->
                                Objects.equals(existing.getStatus(), desired.getStatus())
                                        && Objects.equals(existing.getField(), desired.getField())
                        ))
                .collect(Collectors.toList());

        // Sync the database
        int count = em().createQuery("""
                        DELETE FROM FieldPermission fp
                        WHERE       fp IN :fieldPermissions
                        """)
                .setParameter("fieldPermissions", toBeDeleted)
                .executeUpdate();
        if (count != toBeDeleted.size()) {
            throw new RuntimeException("Unexpected result while deleting field permissions. Expected "
                    + toBeDeleted.size() + " but got " + count + ".");
        }

        // TODO optimize to native SQL (bulk insert) using AuditingComponent to keep the semantics of the auditing fields
        toBeInserted.forEach(st -> st.persist(false));
    }

    /**
     * Convert the params to JPA entities
     */
    private List<FieldPermission> prepareDesiredCustomizations(
            UpdateFieldPermissionsParamsV1 params,
            Map<Long, Status> availableStatusesByUid,
            Map<Long, Field> availableFieldsByUid,
            Tracker tracker, Role role) {

        List<FieldPermission> desiredCustomizations = new ArrayList<>();
        Set<String> paramsProcessed = new HashSet<>();

        if (CollectionUtils.isNotEmpty(params.getFieldPermissions())) {
            params.getFieldPermissions().forEach(p -> {

                // Avoid duplicated params
                String key = p.getStatusUid() + "-" + p.getFieldUid();
                if (paramsProcessed.contains(key))
                    throw new BusinessException(DUPLICATED_PARAMS.name());

                // Add the permission
                FieldPermission fp = new FieldPermission();
                fp.setScope(tracker.getScope());
                fp.setTracker(tracker);
                fp.setRole(role);
                fp.setStatus(availableStatusesByUid.get(p.getStatusUid()));
                if (fp.getStatus() == null)
                    throw new BusinessException(STATUS_NOT_FOUND.name());
                fp.setField(availableFieldsByUid.get(p.getFieldUid()));
                if (fp.getField() == null)
                    throw new BusinessException(FIELD_NOT_FOUND.name());
                fp.setPermission(Permission.getEnum(p.getPermission())
                        .orElseThrow(() -> new BusinessException(PERMISSION_NOT_FOUND.name())));

                // Check if custom permission is not the default one
                if (!fp.getPermission().equals(fp.getField().getPermission())) {
                    desiredCustomizations.add(fp);
                }

                paramsProcessed.add(key);
            });
        }
        return desiredCustomizations;
    }
}
