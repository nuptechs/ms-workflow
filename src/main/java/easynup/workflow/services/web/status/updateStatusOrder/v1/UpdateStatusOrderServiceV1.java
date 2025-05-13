package easynup.workflow.services.web.status.updateStatusOrder.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;
import static easynup.workflow.messages.ServiceError.STATUS_POSITION_EXCEEDS_TOTAL_IN_THIS_SCOPE;

@Service
public class UpdateStatusOrderServiceV1 extends BaseService {

    /**
     * Handles the rearranging of a status position within the same scope. This method identifies the
     * status to be rearranged, validates the new position, and updates the positions of affected statuses
     * in the scope accordingly.
     *
     * @param params The parameters for rearranging the status, including the unique identifier (UID) of
     *               the status and the new desired position within its scope. The new position must be
     *               greater than 0 and within the bounds of the scope.
     * @throws BusinessException If the status with the specified UID is not found, or if the new position
     *                           exceeds the allowed range within the scope.
     */
    @Transactional
    public void handle(UpdateStatusOrderParamsV1 params) {

        // Find
        Status statusToRearrange = findByUid(Status.class, params.getUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Validate
        if (statusToRearrange.getDeletedDate() != null)
            throw new BusinessException(STATUS_NOT_FOUND.name());

        Integer currentPosition = statusToRearrange.getPosition();
        Integer newPosition = params.getPosition();

        // If the position doesn't change, no need to rearrange
        if (currentPosition.equals(newPosition)) {
            return;
        }

        // Get all statuses with the same scope
        List<Status> statusesInSameScope = findStatusesInSameScope(statusToRearrange.getScope());

        // Verify if the new position is valid
        if (newPosition > statusesInSameScope.size()) {
            throw new BusinessException(STATUS_POSITION_EXCEEDS_TOTAL_IN_THIS_SCOPE.name());
        }

        // Update the positions
        if (newPosition < currentPosition) {
            // Moving up: Increase position for statuses in between
            updatePositionsWhenMovingUp(
                    statusToRearrange.getScope(),
                    newPosition,
                    currentPosition - 1);
        } else {
            // Moving down: Decrease position for statuses in between
            updatePositionsWhenMovingDown(
                    statusToRearrange.getScope(),
                    currentPosition + 1,
                    newPosition);
        }

        // Update the target status position
        statusToRearrange.setPosition(newPosition);
        statusToRearrange.merge();
    }

    private List<Status> findStatusesInSameScope(String scope) {

        return em().createQuery("""
                        FROM     Status
                        WHERE    scope = :scope
                        ORDER BY position
                        """, Status.class)
                .setParameter("scope", scope)
                .getResultList();
    }

    private void updatePositionsWhenMovingUp(String scope,
                                             Integer startPosition, Integer endPosition) {

        em().createQuery("""
                        UPDATE Status
                        SET    position = position + 1
                        WHERE  scope = :scope
                               AND position >= :startPosition
                               AND position <= :endPosition
                        """)
                .setParameter("scope", scope)
                .setParameter("startPosition", startPosition)
                .setParameter("endPosition", endPosition)
                .executeUpdate();
    }

    private void updatePositionsWhenMovingDown(String scope,
                                               Integer startPosition, Integer endPosition) {

        em().createQuery("""
                        UPDATE Status
                        SET    position = position - 1
                        WHERE  scope = :scope
                               AND position >= :startPosition
                               AND position <= :endPosition
                        """)
                .setParameter("scope", scope)
                .setParameter("startPosition", startPosition)
                .setParameter("endPosition", endPosition)
                .executeUpdate();
    }
}