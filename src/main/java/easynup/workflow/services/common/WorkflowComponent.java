package easynup.workflow.services.common;

import cloudsupport.services.BaseComponent;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.Tracker;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.List;

import static easynup.workflow.messages.ServiceError.*;

/**
 * Common operations in the endpoints for managing status transitions and field permissions.
 */
@Component
public class WorkflowComponent extends BaseComponent {

    /**
     * Try find and throws exception if not found.
     */
    public Role findRequiredRole(Long roleUid, String orRoleName) {

        // Find the role
        Role role;
        if (roleUid != null) {
            role = findByUid(Role.class, roleUid)
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else if (StringUtils.isNotBlank(orRoleName)) {
            role = findByAttr(Role.class, "name", orRoleName.trim())
                    .orElseThrow(() -> new BusinessException(ROLE_NOT_FOUND.name()));
        }
        else {
            throw new BusinessException(ROLE_NAME_OR_UID_REQUIRED.name());
        }

        // Validate the role
        if (role.getDeletedDate() != null)
            throw new BusinessException(ROLE_NOT_FOUND.name());

        return role;
    }

    /**
     * Try find and throws exception if not found.
     */
    public List<Role> findRequiredRoles(List<Long> roleUids, List<String> orRoleNames) {

        // Find the roles
        List<Role> roles;
        if (CollectionUtils.isNotEmpty(roleUids)) {

            // Distinct the values
            roleUids = roleUids.stream().distinct().toList();

            // Query
            roles = em().createQuery("""
                        FROM      Role
                        WHERE     uid IN (:uids)
                                  AND deletedDate IS NULL
                        """, Role.class)
                    .setParameter("uids", roleUids)
                    .getResultList();

            // Validate if all roles are found
            if (roles.size() != roleUids.size())
                throw new BusinessException(ROLE_NOT_FOUND.name());

        } else if (CollectionUtils.isNotEmpty(orRoleNames)) {

            // Distinct the values
            orRoleNames = orRoleNames.stream().distinct().toList();

            // Query
            roles = em().createQuery("""
                        FROM      Role
                        WHERE     uid IN (:uids)
                                  AND deletedDate IS NULL
                        """, Role.class)
                    .setParameter("uids", roleUids)
                    .getResultList();

            // Validate if all roles are found
            if (roles.size() != roleUids.size())
                throw new BusinessException(ROLE_NOT_FOUND.name());

        } else {
            throw new BusinessException(ROLE_NAME_OR_UID_REQUIRED.name());
        }

        return roles;
    }

    /**
     * Try find and throws exception if not found.
     */
    public Tracker findRequiredTracker(Long trackerUid) {

        // Find the tracker
        Tracker tracker;
        if (trackerUid != null) {
            tracker = findByUid(Tracker.class, trackerUid)
                    .orElseThrow(() -> new BusinessException(TRACKER_NOT_FOUND.name()));
        } else {
            throw new BusinessException(TRACKER_UID_REQUIRED.name());
        }

        // Validate the tracker
        if (tracker.getDeletedDate() != null)
            throw new BusinessException(TRACKER_NOT_FOUND.name());

        return tracker;
    }

    /**
     * Try find and throws exception if not found.
     */
    public List<Tracker> findRequiredTrackers(List<Long> trackerUids) {

        // Find the trackers
        List<Tracker> trackers;
        if (CollectionUtils.isNotEmpty(trackerUids)) {

            // Distinct the values
            trackerUids = trackerUids.stream().distinct().toList();

            // Query
            trackers = em().createQuery("""
                        FROM      Tracker
                        WHERE     uid IN (:uids)
                                  AND deletedDate IS NULL
                        """, Tracker.class)
                    .setParameter("uids", trackerUids)
                    .getResultList();

            // Validate if all trackers are found
            if (trackers.size() != trackerUids.size())
                throw new BusinessException(TRACKER_NOT_FOUND.name());

        } else {
            throw new BusinessException(TRACKER_UID_REQUIRED.name());
        }

        return trackers;
    }

    /**
     * Find available statuses (according to applicability configurations).
     */
    public List<Status> findAvailableStatuses(Tracker tracker) {
        return em().createQuery("""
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
    }

    /**
     * Find available fields (according to applicability and visibility configurations).
     */
    public List<Field> findAvailableFields(Tracker tracker, Role role) {
        return em().createQuery("""
                        FROM      Field field
                        LEFT JOIN field.applicabilities applicability
                        LEFT JOIN field.visibilities visibility
                        WHERE     field.scope = :scope
                                  AND (field.allTrackers = :allTrackers
                                       OR
                                       applicability.tracker = :tracker
                                      )
                                  AND (field.allRoles = :allRoles
                                       OR
                                       visibility.role = :role
                                      )
                        ORDER BY  field.position ASC
                        """, Field.class)
                .setParameter("scope", tracker.getScope())
                .setParameter("allTrackers", true)
                .setParameter("tracker", tracker)
                .setParameter("allRoles", true)
                .setParameter("role", role)
                .getResultList();
    }
}
