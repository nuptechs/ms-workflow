package easynup.workflow.services.web.core.findStatusTransitions.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.persistence.entities.Status;
import easynup.workflow.persistence.entities.StatusTransition;
import easynup.workflow.persistence.entities.Tracker;
import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsStatusV1;
import easynup.workflow.services.web.core.findStatusTransitions.v1.embedded.FindStatusTransitionsTransitionsV1;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class FindStatusTransitionsServiceV1 extends BaseService {

    @Transactional(readOnly = true)
    public FindStatusTransitionsReturnV1 handle(FindStatusTransitionsParamsV1 params) {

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

        // Find configured transitions
        List<StatusTransition> transitions = em().createQuery("""
                                        FROM            StatusTransition status
                                        LEFT JOIN       currentStatus currentStatus
                                        LEFT JOIN       nextStatus nextStatus
                                        LEFT JOIN FETCH StatusTransition.currentStatus
                                        LEFT JOIN FETCH StatusTransition.nextStatus
                                        WHERE           status.scope = :scope
                                                        AND status.role = :role
                                                        AND status.tracker = :tracker
                                        ORDER BY        currentStatus.position ASC, nextStatus.position ASC
                                        """, StatusTransition.class)
                .setParameter("scope", tracker.getScope())
                .setParameter("role", role)
                .setParameter("tracker", tracker)
                .getResultList();

        // Map nextStatus by fromStatus
        Map<Long, List<Long>> transitionsByFromStatus =
                transitions.stream().collect(
                        Collectors.groupingBy(
                                t -> t.getFromStatus().getUid(),
                                Collectors.mapping(t -> t.getNextStatus().getUid(), Collectors.toList())));

        // Convert
        return FindStatusTransitionsReturnV1.builder()
                .scope(tracker.getScope())
                .trackerUid(tracker.getUid())
                .roleUid(role.getUid())
                .availableStatuses(
                        availableStatuses
                                .stream()
                                .map(s -> FindStatusTransitionsStatusV1.builder()
                                        .uid(s.getUid())
                                        .name(s.getName())
                                        .position(s.getPosition())
                                        .closed(s.getClosed())
                                        .build()
                                )
                                .collect(Collectors.toList())
                )
                .transitions(
                        transitionsByFromStatus
                                .entrySet()
                                .stream()
                                .map(s -> FindStatusTransitionsTransitionsV1.builder()
                                        .fromStatus(s.getKey())
                                        .nextStatusUids(s.getValue())
                                        .build()
                                )
                                .collect(Collectors.toUnmodifiableList())
                )
                .build();
    }
}
