package easynup.workflow.services.web.tracker.updateTrackerOrder.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Tracker;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static easynup.workflow.messages.ServiceError.TRACKER_NOT_FOUND;
import static easynup.workflow.messages.ServiceError.TRACKER_POSITION_EXCEEDS_TOTAL_IN_THIS_SCOPE;

@Service
public class UpdateTrackerOrderServiceV1 extends BaseService {

    /**
     * Handles the rearrangement of a tracker within its scope by updating its position
     * and adjusting the positions of other relevant trackers in the same scope.
     *
     * This method ensures that the tracker is moved to the desired position and the
     * positions of other trackers are rearranged accordingly within the specified scope.
     * If the position does not change or if the provided position is invalid, it will
     * either skip the rearrangement or throw an exception.
     *
     * @param params Object containing the UID of the tracker to rearrange and the new
     *               position of the tracker within the same scope.
     *               - params.getUid(): The unique identifier of the tracker to be rearranged.
     *               - params.getPosition(): The new position for the tracker, starting from 1.
     *
     * @throws BusinessException if the tracker is not found or the provided position
     *         exceeds the total number of trackers in the specified scope.
     */
    @Transactional
    public void handle(UpdateTrackerOrderParamsV1 params) {

        // Find
        Tracker trackerToRearrange = findByUid(Tracker.class, params.getUid())
                .orElseThrow(() -> new BusinessException(TRACKER_NOT_FOUND.name()));

        // Validate
        if (trackerToRearrange.getDeletedDate() != null)
            throw new BusinessException(TRACKER_NOT_FOUND.name());

        Integer currentPosition = trackerToRearrange.getPosition();
        Integer newPosition = params.getPosition();

        // If the position doesn't change, no need to rearrange
        if (currentPosition.equals(newPosition)) {
            return;
        }

        // Get all trackers with the same scope
        List<Tracker> trackersInSameScope = findTrackersInSameScope(trackerToRearrange.getScope());

        // Verify if the new position is valid
        if (newPosition > trackersInSameScope.size()) {
            throw new BusinessException(TRACKER_POSITION_EXCEEDS_TOTAL_IN_THIS_SCOPE.name());
        }

        // Update the positions
        if (newPosition < currentPosition) {
            // Moving up: Increase position for trackers in between
            updatePositionsWhenMovingUp(
                    trackerToRearrange.getScope(),
                    newPosition,
                    currentPosition - 1);
        } else {
            // Moving down: Decrease position for trackers in between
            updatePositionsWhenMovingDown(
                    trackerToRearrange.getScope(),
                    currentPosition + 1,
                    newPosition);
        }

        // Update the target tracker position
        trackerToRearrange.setPosition(newPosition);
        trackerToRearrange.merge();
    }

    private List<Tracker> findTrackersInSameScope(String scope) {

        return em().createQuery("""
                        FROM     Tracker
                        WHERE    scope = :scope
                        ORDER BY position
                        """, Tracker.class)
                .setParameter("scope", scope)
                .getResultList();
    }

    private void updatePositionsWhenMovingUp(String scope,
                                             Integer startPosition, Integer endPosition) {

        em().createQuery("""
                        UPDATE Tracker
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
                        UPDATE Tracker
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