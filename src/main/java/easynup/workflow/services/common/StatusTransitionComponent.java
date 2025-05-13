package easynup.workflow.services.common;

import cloudsupport.services.BaseComponent;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.persistence.entities.Tracker;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Common operations in the endpoints for managing status transitions.
 */
@Component
public class StatusTransitionComponent extends BaseComponent {

    /**
     * Find configured transitions with fetch of from and next status.
     *
     * @param availableStatuses must be the result from {@link WorkflowComponent#findAvailableStatuses(Tracker)}.
     */
    public List<StatusTransition> findTransitionsFetchStatuses(
            Tracker tracker, Role role, List<Status> availableStatuses) {

        // Find configured transitions
        List<StatusTransition> existingTransitions = em().createQuery("""
                        FROM            StatusTransition status
                        LEFT JOIN       fromStatus fromStatus
                        LEFT JOIN       nextStatus nextStatus
                        LEFT JOIN FETCH StatusTransition.fromStatus
                        LEFT JOIN FETCH StatusTransition.nextStatus
                        WHERE           status.scope = :scope
                                        AND status.role = :role
                                        AND status.tracker = :tracker
                        ORDER BY        fromStatus.position ASC, nextStatus.position ASC
                        """, StatusTransition.class)
                .setParameter("scope", tracker.getScope())
                .setParameter("role", role)
                .setParameter("tracker", tracker)
                .getResultList();

        // Validate database consistency
        List<StatusTransition> invalidExistingTransitions = existingTransitions
                .stream()
                .filter(t ->
                        (t.getFromStatus() == null || availableStatuses.contains(t.getFromStatus()))
                                && availableStatuses.contains(t.getNextStatus())
                )
                .collect(Collectors.toUnmodifiableList());
        if (!invalidExistingTransitions.isEmpty()) {
            logger.warn("Invalid existing status transitions found: {} [scope {} tracker {} role {}]",
                    invalidExistingTransitions.size(), tracker.getScope(), tracker.getUid(), role.getUid());
            existingTransitions.removeAll(invalidExistingTransitions);
        }

        return existingTransitions;
    }
}
