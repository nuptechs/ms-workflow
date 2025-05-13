package easynup.workflow.services.common;

import cloudsupport.services.BaseComponent;
import easynup.workflow.persistence.entities.*;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Common operations in the endpoints for managing field permissions.
 */
@Component
public class FieldPermissionComponent extends BaseComponent {

    /**
     * Find configured permissions with fetch of field and status.
     *
     * @param availableStatuses must be the result from {@link WorkflowComponent#findAvailableStatuses(Tracker)}.
     * @param availableFields must be the result from {@link WorkflowComponent#findAvailableFields(Tracker, Role)}.
     */
    public List<FieldPermission> findFieldPermissionsFetchFieldStatus(
            Tracker tracker, Role role, List<Status> availableStatuses, List<Field> availableFields) {

        // Find configured permissions
        List<FieldPermission> existingFieldPermissions = em().createQuery("""
                        FROM            FieldPermission
                        LEFT JOIN FETCH FieldPermission.field
                        LEFT JOIN FETCH FieldPermission.status
                        WHERE           scope = :scope
                                        AND role = :role
                                        AND tracker = :tracker
                        ORDER BY        field.position ASC, status.position ASC
                        """, FieldPermission.class)
                .setParameter("scope", tracker.getScope())
                .setParameter("role", role)
                .setParameter("tracker", tracker)
                .getResultList();

        // Validate database consistency
        List<FieldPermission> invalidExistingFieldPermissions = existingFieldPermissions
                .stream()
                .filter(f ->
                        availableStatuses.contains(f.getStatus())
                                && availableFields.contains(f.getField())
                )
                .collect(Collectors.toUnmodifiableList());
        if (!invalidExistingFieldPermissions.isEmpty()) {
            logger.warn("Invalid existing field permissions found: {} [scope {} tracker {} role {}]",
                    invalidExistingFieldPermissions.size(), tracker.getScope(), tracker.getUid(), role.getUid());
            existingFieldPermissions.removeAll(invalidExistingFieldPermissions);
        }

        return existingFieldPermissions;
    }
}
