package easynup.workflow.services.web.field.findFields.v1;

import cloudsupport.services.BaseService;
import easynup.workflow.persistence.entities.Field;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class FindFieldsServiceV1 extends BaseService {

    /**
     * Handles the input parameters to fetch and construct a list of fields that are not deleted,
     * and orders them by scope and name in ascending order. The method filters out any fields that
     * are marked as deleted and converts the database entities into a more user-friendly representation.
     *
     * @param params Input parameters for fetching the fields. Currently, this object does not hold any attributes.
     * @return A {@link FindFieldsReturnV1} object containing a list of fields, each represented by
     *         {@link FindFieldsReturnFieldV1}, with their attributes such as UID, scope, name, position,
     *         and various field configurations.
     */
    public FindFieldsReturnV1 handle(FindFieldsParamsV1 params) {

        return FindFieldsReturnV1.builder()
                .list(
                        em().createQuery("""
                                        FROM       Field
                                        WHERE      deletedBy IS NULL
                                        ORDER BY   scope, name ASC
                                        """, Field.class)
                                .getResultList()
                                .stream()
                                .map(f -> FindFieldsReturnFieldV1.builder()
                                        .uid(f.getUid())
                                        .scope(f.getScope())
                                        .name(f.getName())
                                        .position(f.getPosition())
                                        .required(f.getRequired())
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
