package easynup.workflow.services.web.status.findStatus.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Status;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static easynup.workflow.messages.ServiceError.STATUS_NOT_FOUND;

@Service
public class FindStatusServiceV1 extends BaseService {

    /**
     * Handles the retrieval of a status record based on the given parameters.
     * The method fetches the status entity using the provided UID and maps its
     * attributes to a return object.
     *
     * @param params the parameters containing the UID of the status to retrieve
     * @return a {@link FindStatusReturnV1} object containing the attributes of the requested status
     * @throws BusinessException if the status with the given UID is not found
     */
    @Transactional(readOnly = true)
    public FindStatusReturnV1 handle(FindStatusParamsV1 params) {

        // Find
        Status status = findByUid(Status.class, params.getUid())
                .orElseThrow(() -> new BusinessException(STATUS_NOT_FOUND.name()));

        // Validate
        if (status.getDeletedDate() != null)
            throw new BusinessException(STATUS_NOT_FOUND.name());

        return FindStatusReturnV1.builder()
                .uid(status.getUid())
                .scope(status.getScope())
                .name(status.getName())
                .position(status.getPosition())
                .closed(status.getClosed())
                .allTrackers(status.getAllTrackers())
                .build();
    }
}