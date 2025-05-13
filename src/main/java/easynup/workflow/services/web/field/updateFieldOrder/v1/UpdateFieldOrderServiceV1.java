package easynup.workflow.services.web.field.updateFieldOrder.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateFieldOrderServiceV1 extends BaseService {

    /**
     * Handles the reordering of a specified field within its scope. The method adjusts field positions
     * when a field's order within the scope is updated. It ensures logical consistency of the positions
     * and validates that the new position is valid. Built-in fields cannot be rearranged.
     *
     * @param params the parameters containing the UID of the field to be rearranged and its new position
     *               within the same scope
     * @throws BusinessException if the field is not found, if the field is a built-in field, or if the
     *                            new position is invalid.
     */
    @Transactional
    public void handle(UpdateFieldOrderParamsV1 params) {

        // Find
        Field fieldToRearrange = findByUid(Field.class, params.getUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

        // Validate
        if (fieldToRearrange.getDeletedDate() != null)
            throw new BusinessException(FIELD_NOT_FOUND.name());

        // Deny built in
        if (Boolean.TRUE.equals(fieldToRearrange.getBuiltIn()))
            throw new BusinessException(CANNOT_REARRANGE_BUILTIN_FIELD.name());

        Integer currentPosition = fieldToRearrange.getPosition();
        Integer newPosition = params.getPosition();

        // If the position doesn't change, no need to rearrange
        if (currentPosition.equals(newPosition)) {
            return;
        }

        // Get all fields with the same scope
        List<Field> fieldsInSameScope = findFieldsInSameScope(fieldToRearrange.getScope());

        // Verify if the new position is valid
        if (newPosition > fieldsInSameScope.size()) {
            throw new BusinessException(FIELD_POSITION_EXCEEDS_TOTAL_IN_THIS_SCOPE.name());
        }

        // Update the positions
        if (newPosition < currentPosition) {
            // Moving up: Increase position for fields in between
            updatePositionsWhenMovingUp(
                    fieldToRearrange.getScope(),
                    newPosition,
                    currentPosition - 1);
        } else {
            // Moving down: Decrease position for fields in between
            updatePositionsWhenMovingDown(
                    fieldToRearrange.getScope(),
                    currentPosition + 1,
                    newPosition);
        }

        // Update the target field position
        fieldToRearrange.setPosition(newPosition);
        fieldToRearrange.merge();
    }

    private List<Field> findFieldsInSameScope(String scope) {

        return em().createQuery("""
                        FROM     Field
                        WHERE    scope = :scope
                                 AND builtIn IS FALSE
                        ORDER BY position
                        """, Field.class)
                .setParameter("scope", scope)
                .getResultList();
    }

    private void updatePositionsWhenMovingUp(String scope,
                                             Integer startPosition, Integer endPosition) {

        em().createQuery("""
                        UPDATE Field
                        SET    position = position + 1
                        WHERE  scope = :scope
                               AND builtIn IS FALSE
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
                        UPDATE Field
                        SET    position = position - 1
                        WHERE  scope = :scope
                               AND builtIn IS FALSE
                               AND position >= :startPosition
                               AND position <= :endPosition
                        """)
                .setParameter("scope", scope)
                .setParameter("startPosition", startPosition)
                .setParameter("endPosition", endPosition)
                .executeUpdate();
    }
}