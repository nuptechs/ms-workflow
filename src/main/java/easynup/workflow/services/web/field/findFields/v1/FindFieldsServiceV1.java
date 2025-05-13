package easynup.workflow.services.web.field.findFields.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.services.web.field.findFields.v1.embedded.FindFieldsFieldV1;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FindFieldsServiceV1 extends BaseService {

    private static final String TEMPLATE = """
                FROM       Field
                WHERE      deletedDate IS NULL #scopeFilter#
                ORDER BY   scope ASC, position ASC
                """;

    /**
     * Handles the input parameters to fetch and construct a list of fields that are not deleted,
     * and orders them by scope and position. The method filters out any fields that
     * are marked as deleted and converts the database entities into a more user-friendly representation.
     *
     * @param params Input parameters for fetching the fields. Currently, this object does not hold any attributes.
     * @return A {@link FindFieldsReturnV1} object containing a list of fields, each represented by
     *         {@link FindFieldsFieldV1}, with their attributes.
     */
    @Transactional(readOnly = true)
    public FindFieldsReturnV1 handle(FindFieldsParamsV1 params) {

        // Filters
        String jpql = TEMPLATE.replace("#scopeFilter#",
                params.getScope() != null ? "AND scope = :scope" : "");

        // Bind
        TypedQuery<Field> query = em().createQuery(jpql, Field.class);
        if (params.getScope() != null) {
            query.setParameter("scope", params.getScope());
        }

        // Query
        List<Field> items = query.getResultList();

        // Convert
        return FindFieldsReturnV1.builder()
                .list(items
                        .stream()
                        .map(f -> FindFieldsFieldV1.builder()
                                .uid(f.getUid())
                                .scope(f.getScope())
                                .name(f.getName())
                                .position(f.getPosition())
                                // TODO voltar modo redmine?
                                // .required(f.getRequired())
                                .permission(f.getPermission().getId())
                                .filter(f.getFilter())
                                .searchable(f.getSearchable())
                                .allRoles(f.getAllRoles())
                                .allTrackers(f.getAllTrackers())
                                .format(f.getFormat())
                                .description(f.getDescription())
                                .builtIn(f.getBuiltIn())
                                .build()
                        )
                        .collect(Collectors.toList())
                )
                .build();
    }
}
