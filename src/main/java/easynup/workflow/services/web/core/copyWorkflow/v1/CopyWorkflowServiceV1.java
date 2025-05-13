package easynup.workflow.services.web.core.copyWorkflow.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.common.AuditingComponent;
import easynup.workflow.services.common.WorkflowComponent;
import jakarta.inject.Inject;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

import static easynup.workflow.messages.ServiceError.TRACKERS_MUST_HAVE_SAME_SCOPE;

@Service
public class CopyWorkflowServiceV1 extends BaseService {

    @Inject
    private WorkflowComponent workflowComponent;
    @Inject
    private AuditingComponent auditingComponent;

    /**
     * Handles the copying of workflow configuration elements, such as field visibility,
     * field applicability, status applicability, status transitions, and field permissions,
     * from a source role and tracker to one or more destination roles and trackers.
     *
     * @param params The parameters defining the source and destination roles and trackers. Includes:
     *               - fromTrackerUid: UID of the source tracker.
     *               - fromRoleUid: UID of the source role (optional if fromRoleName is provided).
     *               - fromRoleName: Name of the source role (optional if fromRoleUid is provided).
     *               - toTrackerUids: List of UIDs of the destination trackers.
     *               - toRoleUids: List of UIDs of the destination roles (optional if toRoleNames are provided).
     *               - toRoleNames: List of names of the destination roles (optional if toRoleUids are provided).
     */
    @Transactional
    public void handle(CopyWorkflowParamsV1 params) {

        // Find
        Tracker trackerFrom = workflowComponent.findRequiredTracker(params.getFromTrackerUid());
        Role roleFrom = workflowComponent.findRequiredRole(params.getFromRoleUid(), params.getFromRoleName());
        List<Tracker> trackersTo = workflowComponent.findRequiredTrackers(params.getToTrackerUids());
        List<Role> rolesTo = workflowComponent.findRequiredRoles(params.getToRoleUids(), params.getToRoleNames());

        // Validate scope consistency
        if (!trackersTo.stream().allMatch(t -> t.getScope().equals(trackerFrom.getScope()))) {
            throw new BusinessException(TRACKERS_MUST_HAVE_SAME_SCOPE.name());
        }

        // Copy custom field visibility configuration to the destination roles
        this.copyFieldVisibility(roleFrom, rolesTo);

        // Copy custom field applicability configuration to the destination trackers
        this.copyFieldApplicability(trackerFrom, trackersTo);

        // Copy custom status applicability configuration to the destination trackers
        this.copyStatusApplicability(trackerFrom, trackersTo);

        // Copy status transitions to the destination roles and trackers
        this.copyStatusTransitions(trackerFrom, roleFrom, trackersTo, rolesTo);

        // Copy field permission customizations to the destination roles and trackers
        this.copyFieldPermissions(trackerFrom, roleFrom, trackersTo, rolesTo);
    }

    private void copyFieldVisibility(Role roleFrom, List<Role> rolesTo) {

        // Cleans up existing configurations
        em().createQuery("""
                        DELETE FROM   FieldVisibility
                        WHERE         role IN (:rolesTo)
                        """)
                .setParameter("rolesTo", rolesTo)
                .executeUpdate();

        // Copy
        rolesTo.forEach(roleTo -> {
            em().createNativeQuery("""
                            INSERT INTO FieldVisibility (role_id, field_id, createdBy, createdDate)
                            SELECT      :roleTo, field_id, :createdBy, :createdDate
                            FROM        FieldVisibility
                            WHERE       role_id = :roleFrom
                            """)
                    .setParameter("roleFrom", roleFrom.getId())
                    .setParameter("roleTo", roleTo.getId())
                    .setParameter("createdBy", auditingComponent.getAuditor())
                    .setParameter("createdDate", OffsetDateTime.now());
        });
    }

    private void copyFieldApplicability(Tracker trackerFrom, List<Tracker> trackersTo) {

        // Cleans up existing configurations
        em().createQuery("""
                        DELETE FROM   FieldApplicability
                        WHERE         tracker IN (:trackersTo)
                        """)
                .setParameter("trackersTo", trackersTo)
                .executeUpdate();

        // Copy
        trackersTo.forEach(trackerTo -> {
            em().createNativeQuery("""
                            INSERT INTO FieldApplicability (tracker_id, field_id, createdBy, createdDate)
                            SELECT      :trackerTo, field_id, :createdBy, :createdDate
                            FROM        FieldApplicability
                            WHERE       tracker_id = :trackerFrom
                            """)
                    .setParameter("trackerFrom", trackerFrom.getId())
                    .setParameter("trackerTo", trackerTo.getId())
                    .setParameter("createdBy", auditingComponent.getAuditor())
                    .setParameter("createdDate", OffsetDateTime.now());
        });
    }

    private void copyStatusApplicability(Tracker trackerFrom, List<Tracker> trackersTo) {

        // Cleans up existing configurations
        em().createQuery("""
                        DELETE FROM   StatusApplicability
                        WHERE         tracker IN (:trackersTo)
                        """)
                .setParameter("trackersTo", trackersTo)
                .executeUpdate();

        // Copy
        trackersTo.forEach(trackerTo -> {
            em().createNativeQuery("""
                            INSERT INTO StatusApplicability (tracker_id, field_id, createdBy, createdDate)
                            SELECT      :trackerTo, field_id, :createdBy, :createdDate
                            FROM        StatusApplicability
                            WHERE       tracker_id = :trackerFrom
                            """)
                    .setParameter("trackerFrom", trackerFrom.getId())
                    .setParameter("trackerTo", trackerTo.getId())
                    .setParameter("createdBy", auditingComponent.getAuditor())
                    .setParameter("createdDate", OffsetDateTime.now());
        });
    }

    private void copyStatusTransitions(Tracker trackerFrom, Role roleFrom, List<Tracker> trackersTo, List<Role> rolesTo) {

        // Cleans up existing configurations
        em().createQuery("""
                        DELETE FROM   StatusTransition
                        WHERE         tracker IN (:trackersTo)
                                      AND role IN (:rolesTo)
                                      AND scope = :scope
                        """)
                .setParameter("trackersTo", trackersTo)
                .setParameter("rolesTo", rolesTo)
                .setParameter("scope", trackerFrom.getScope())
                .executeUpdate();

        // Copy
        rolesTo.forEach(roleTo -> {
            trackersTo.forEach(trackerTo -> {
                em().createNativeQuery("""
                            INSERT INTO StatusTransition (scope, tracker_id, role_id, fromStatus_id, nextStatus_id, createdBy, createdDate)
                            SELECT      scope, :trackerTo, :roleTo, fromStatus_id, nextStatus_id, :createdBy, :createdDate
                            FROM        StatusTransition
                            WHERE       tracker_id = :trackerFrom
                                        AND role_id = :roleFrom
                                        AND scope = :scope
                            """)
                        .setParameter("trackerFrom", trackerFrom.getId())
                        .setParameter("trackerTo", trackerTo.getId())
                        .setParameter("roleFrom", roleFrom.getId())
                        .setParameter("roleTo", roleTo.getId())
                        .setParameter("scope", trackerFrom.getScope())
                        .setParameter("createdBy", auditingComponent.getAuditor())
                        .setParameter("createdDate", OffsetDateTime.now());
            });
        });
    }

    private void copyFieldPermissions(Tracker trackerFrom, Role roleFrom, List<Tracker> trackersTo, List<Role> rolesTo) {

        // Cleans up existing configurations
        em().createQuery("""
                        DELETE FROM   FieldPermission
                        WHERE         tracker IN (:trackersTo)
                                      AND role IN (:rolesTo)
                                      AND scope = :scope
                        """)
                .setParameter("trackersTo", trackersTo)
                .setParameter("rolesTo", rolesTo)
                .setParameter("scope", trackerFrom.getScope())
                .executeUpdate();

        // Copy
        rolesTo.forEach(roleTo -> {
            trackersTo.forEach(trackerTo -> {
                em().createNativeQuery("""
                            INSERT INTO FieldPermission (scope, tracker_id, role_id, status_id, field_id, permission, createdBy, createdDate)
                            SELECT      scope, :trackerTo, :roleTo, status_id, field_id, permission, :createdBy, :createdDate
                            FROM        FieldPermission
                            WHERE       tracker_id = :trackerFrom
                                        AND role_id = :roleFrom
                                        AND scope = :scope
                            """)
                        .setParameter("trackerFrom", trackerFrom.getId())
                        .setParameter("trackerTo", trackerTo.getId())
                        .setParameter("roleFrom", roleFrom.getId())
                        .setParameter("roleTo", roleTo.getId())
                        .setParameter("scope", trackerFrom.getScope())
                        .setParameter("createdBy", auditingComponent.getAuditor())
                        .setParameter("createdDate", OffsetDateTime.now());
            });
        });
    }
}
