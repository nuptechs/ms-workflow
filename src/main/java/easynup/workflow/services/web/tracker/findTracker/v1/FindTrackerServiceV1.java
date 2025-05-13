package easynup.workflow.services.web.tracker.findTracker.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Tracker;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;
import static easynup.workflow.messages.ServiceError.TRACKER_NOT_FOUND;

@Service
public class FindTrackerServiceV1 extends BaseService {

    @Transactional(readOnly = true)
    public FindTrackerReturnV1 handle(FindTrackerParamsV1 params) {

        // Find
        Tracker tracker = findByUid(Tracker.class, params.getUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Validate
        if (tracker.getDeletedDate() != null)
            throw new BusinessException(TRACKER_NOT_FOUND.name());

        return FindTrackerReturnV1.builder()
                .uid(tracker.getUid())
                .scope(tracker.getScope())
                .name(tracker.getName())
                .position(tracker.getPosition())
                .defaultStatusUid(tracker.getDefaultStatus() != null ? tracker.getDefaultStatus().getUid() : null)
                .build();
    }
}