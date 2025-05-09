package easynup.workflow.services.web.core.updateStatusTransitions.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.persistence.entities.Tracker;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateStatusTransitionsServiceV1 extends BaseService {

    @Transactional
    public void handle(UpdateStatusTransitionsParamsV1 params) {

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

        // Map available statuses by UID
        Map<Long, Status> availableStatusesByUid = availableStatuses.stream()
                .collect(Collectors.toMap(
                        Status::getUid,
                        status -> status
                ));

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

        // Prepares the list of desired transitions based on the params
        List<StatusTransition> desiredTransitions = new ArrayList<>();
        Set<String> desiredTransitionsProcessed = new HashSet<>();
        if (CollectionUtils.isNotEmpty(params.getAllowedTransitions())) {
            params.getAllowedTransitions().forEach(t -> {
                t.getNextStatusUids().forEach(nextStatusUid -> {

                    // Avoid duplicated transitions (ALREADY DONE BY @Valid)
                    String key = t.getFromStatus() + "->" + nextStatusUid;
                    if (desiredTransitionsProcessed.contains(key))
                        return;

                    // Add the transition
                    StatusTransition st = new StatusTransition();
                    st.setScope(tracker.getScope());
                    st.setRole(role);
                    st.setTracker(tracker);
                    if (t.getFromStatus() != null) { // From may be null
                        st.setFromStatus(availableStatusesByUid.get(t.getFromStatus()));
                        if (st.getFromStatus() == null)
                            throw new BusinessException(STATUS_NOT_FOUND.name());
                    }
                    st.setNextStatus(availableStatusesByUid.get(nextStatusUid));
                    if (st.getNextStatus() == null)
                        throw new BusinessException(STATUS_NOT_FOUND.name());
                    
                    desiredTransitions.add(st);
                    desiredTransitionsProcessed.add(key);
                });
            });
        }

        // Filter StatusTransition to be deleted from database
        List<StatusTransition> toBeDeleted = existingTransitions.stream()
                .filter(existing -> desiredTransitions.stream()
                        .noneMatch(desired ->
                                Objects.equals(
                                        existing.getFromStatus() != null ? existing.getFromStatus().getUid() : null,
                                        desired.getFromStatus() != null ? desired.getFromStatus().getUid() : null
                                ) &&
                                        Objects.equals(
                                                existing.getNextStatus().getUid(),
                                                desired.getNextStatus().getUid()
                                        )
                        ))
                .collect(Collectors.toList());

        // StatusTransition to be inserted into to database
        List<StatusTransition> toBeInserted = desiredTransitions.stream()
                .filter(desired -> existingTransitions.stream()
                        .noneMatch(existing ->
                                Objects.equals(
                                        existing.getFromStatus() != null ? existing.getFromStatus().getUid() : null,
                                        desired.getFromStatus() != null ? desired.getFromStatus().getUid() : null
                                ) &&
                                        Objects.equals(
                                                existing.getNextStatus().getUid(),
                                                desired.getNextStatus().getUid()
                                        )
                        ))
                .collect(Collectors.toList());

        // Sync the database
        int count = em().createQuery("""
                        DELETE FROM StatusTransition st
                        WHERE       st IN :transitions""")
                .setParameter("transitions", toBeDeleted)
                .executeUpdate();
        if (count != toBeDeleted.size()) {
            throw new RuntimeException("Unexpected result while deleting transitions. Expected "
                    + toBeDeleted.size() + " but got " + count + ".");
        }
        toBeInserted.forEach(st -> st.persist(false));

    }
}
