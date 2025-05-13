package easynup.workflow.services.web.field.findFieldVisibility.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.FieldVisibility;
import easynup.workflow.persistence.entities.Role;
import easynup.workflow.services.web.field.findFieldVisibility.v1.embedded.FindFieldVisibilityCustomizationV1;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.FIELD_NOT_FOUND;

@Service
public class FindFieldVisibilityServiceV1 extends BaseService {

    /**
     * Handles fetching the visibility details of a field including its roles and customizations.
     * The method retrieves the specified field, fetches all associated roles, and identifies the
     * customizations related to the field's visibility for each role. It then returns a structured
     * response containing the field details and its role-based visibility customizations.
     *
     * @param params Parameters containing the UID of the field whose visibility details are to be fetched.
     * @return A structured object containing the field details, its scope, name, visibility status
     *         across all roles, and a list of roles with their respective visibility statuses.
     */
    @Transactional(readOnly = true)
    public FindFieldVisibilityReturnV1 handle(FindFieldVisibilityParamsV1 params) {

        // Find the field
        Field field = findByUid(Field.class, params.getUid())
                .orElseThrow(() -> new BusinessException(FIELD_NOT_FOUND.name()));

        // Validate
        if (field.getDeletedDate() != null)
            throw new BusinessException(FIELD_NOT_FOUND.name());

        // Find the roles
        List<Role> roles = em().createQuery("""
                        FROM       Role
                        WHERE      deletedDate IS NULL
                        ORDER BY   position ASC
                        """, Role.class)
                .getResultList();

        // Find customizations
        List<FieldVisibility> customizations = em().createQuery("""
                        FROM            FieldVisibility
                        LEFT JOIN FETCH FieldVisibility.role
                        WHERE           field = :field
                        """, FieldVisibility.class)
                .setParameter("field", field)
                .getResultList();

        // Index customizations by role UID
        Map<Long, FieldVisibility> customizationMap = customizations.stream()
                .collect(Collectors.toMap(
                        c -> c.getRole().getUid(),
                        Function.identity()
                ));

        // Match roles and customizations
        List<FindFieldVisibilityCustomizationV1> customizationList = new ArrayList<>();
        for (Role role : roles) {
            boolean isVisible = customizationMap.containsKey(role.getUid());

            customizationList.add(FindFieldVisibilityCustomizationV1.builder()
                    .roleUid(role.getUid())
                    .roleName(role.getName())
                    .visible(isVisible)
                    .build());
        }
        
        return FindFieldVisibilityReturnV1.builder()
                .uid(field.getUid())
                .scope(field.getScope())
                .name(field.getName())
                .customizations(customizationList)
                .allRoles(field.getAllRoles())
                .build();
    }
}