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
     * Find configured permissions.
     *
     * @param availableStatuses must be the result from {@link WorkflowComponent#findAvailableStatuses(Tracker)}.
     * @param availableFields must be the result from {@link WorkflowComponent#findAvailableFields(Tracker, Role)}.
     */
    public List<FieldPermission> findExistingCustomizations(
            Tracker tracker, Role role, List<Status> availableStatuses, List<Field> availableFields) {

        // Find configured permissions
        List<FieldPermission> existingCustomizations = em().createQuery("""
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

        // Validate database consistency
        List<FieldPermission> invalidExistingCustomizations = existingCustomizations
                .stream()
                .filter(f ->
                        availableStatuses.contains(f.getStatus())
                                && availableFields.contains(f.getField())
                )
                .collect(Collectors.toUnmodifiableList());
        if (!invalidExistingCustomizations.isEmpty()) {
            logger.warn("Invalid existing field permissions found: {} [scope {} tracker {} role {}]",
                    invalidExistingCustomizations.size(), tracker.getScope(), tracker.getUid(), role.getUid());
            existingCustomizations.removeAll(invalidExistingCustomizations);
        }

        return existingCustomizations;
    }
}
