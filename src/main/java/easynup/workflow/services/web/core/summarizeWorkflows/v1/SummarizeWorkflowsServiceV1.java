package easynup.workflow.services.web.core.summarizeWorkflows.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.services.web.core.describeTrackerState.v1.DescribeTrackerStateParamsV1;
import easynup.workflow.services.web.core.summarizeWorkflows.v1.embedded.SummarizeWorkflowsCountsV1;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SummarizeWorkflowsServiceV1 extends BaseService {

    /**
     * Handles the summarization of workflows by computing counts of various configuration records
     * and retrieving associated scopes for a given tracker state.
     *
     * @param params an object containing parameters related to the tracker state, including tracker UID,
     *               role name or UID, and the current status UID.
     * @return a {@code SummarizeWorkflowsReturnV1} object containing the list of existing scopes and the
     *         counts of various configuration records such as fields, roles, statuses, trackers, field permissions,
     *         status transitions, and inactive records.
     */
    @Transactional(readOnly = true)
    public SummarizeWorkflowsReturnV1 handle(DescribeTrackerStateParamsV1 params) {

        SummarizeWorkflowsCountsV1 counts = SummarizeWorkflowsCountsV1.builder()
                .fieldCount(count("Field", true))
                .roleCount(count("Role", true))
                .statusCount(count("Status", true))
                .trackerCount(count("Tracker", true))
                .fieldPermissionCount(count("FieldPermission", false))
                .statusTransitionCount(count("StatusTransition", false))
                .inactiveRecordCount(countInactiveRecords())
                .build();

        return SummarizeWorkflowsReturnV1.builder()
                .scopes(findScopes())
                .counts(counts)
                .build();
    }

    private int count(String table, boolean softDeleteApplies) {
        return (int) em().createNativeQuery("""
                                SELECT COUNT(1) FROM %s %s
                                """
                                .formatted(table, softDeleteApplies ? "" : "WHERE deletedDate IS NULL")
                        , Long.class)
                .getSingleResult();
    }

    private int countInactiveRecords() {
        return (int) em().createNativeQuery("""
                                SELECT COUNT(1) FROM Field WHERE deletedDate IS NOT NULL
                                +
                                SELECT COUNT(1) FROM Role WHERE deletedDate IS NOT NULL
                                +
                                SELECT COUNT(1) FROM Status WHERE deletedDate IS NOT NULL
                                +
                                SELECT COUNT(1) FROM Tracker WHERE deletedDate IS NOT NULL
                                """
                        , Long.class)
                .getSingleResult();
    }

    private List<String> findScopes() {
        return em().createNativeQuery("""
                        SELECT scope FROM (
                            SELECT scope
                            FROM   Field
                            WHERE  deletedDate IS NULL
                            
                            UNION
                            
                            SELECT scope
                            FROM   Status
                            WHERE  deletedDate IS NULL
                            
                            UNION
                            
                            SELECT scope
                            FROM   Tracker
                            WHERE  deletedDate IS NULL   
                        ) sq 
                        ORDER BY scope                     
                        """, String.class)
                .getResultList();
    }
}
