package easynup.workflow.services.web.field.updateFieldVisibility.v1;

import cloudsupport.services.BaseService;
import cloudsupport.services.BusinessException;
import easynup.workflow.persistence.entities.Field;
import easynup.workflow.persistence.entities.FieldPermission;
import easynup.workflow.persistence.entities.FieldVisibility;
import easynup.workflow.persistence.entities.Role;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import static easynup.workflow.messages.ServiceError.*;

@Service
public class UpdateFieldVisibilityServiceV1 extends BaseService {

    @Transactional
    public void handle(UpdateFieldVisibilityParamsV1 params) {

        // Check params
        if (Boolean.TRUE.equals(params.getAllRoles())) {
            if (CollectionUtils.isNotEmpty(params.getRolesUid())) {
                throw new BusinessException(CANNOT_ASSIGN_CUSTOM_ROLES_FOR_GLOBALLY_VISIBLE_FIELD.name());
            }
        }

        // Find the field
        Field field = findByUid(Field.class, params.getFieldUid())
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

        // Index roles by UID
        Map<Long, Role> roleMap = roles.stream()
                .collect(Collectors.toMap(
                        Role::getUid,
                        Function.identity()
                ));

        // Check for invalid role UIDs in the params
        if (CollectionUtils.isNotEmpty(params.getRolesUid())) {
            boolean allRolesValid = params.getRolesUid().stream()
                    .allMatch(roleMap::containsKey);

            if (!allRolesValid) {
                throw new BusinessException(ROLE_NOT_FOUND.name());
            }
        }

        // Find current customizations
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

        // Case 1: If `allRoles`, update the field entity and delete all existing customizations
        if (Boolean.TRUE.equals(params.getAllRoles())) {
            field.setAllRoles(true);
            field.merge();
            em().createQuery("""
                        DELETE FROM FieldVisibility
                        WHERE       field = :field
                        """, FieldVisibility.class)
                    .setParameter("field", field)
                    .executeUpdate();
        }

        // Case 2: If not `allRoles`, update the field entity (clear the flag) and sync the customizations,
        // inserting new ones and deleting the ones that are no longer applicable
        else {
            field.setAllRoles(false);
            field.merge();

            // Deleting the ones that are no longer applicable
            for (FieldVisibility customization : customizations) {
                boolean isVisible = params.getRolesUid().contains(customization.getRole().getUid());
                if (!isVisible) {

                    // Remove the field visibility to the role
                    customization.remove();

                    // Remove the field permissions associated to the role
                    em().createQuery("""
                                    DELETE FROM FieldPermission
                                    WHERE       field = :field
                                                AND role = :role
                                    """, FieldPermission.class)
                            .setParameter("field", field)
                            .setParameter("role", customization.getRole())
                            .executeUpdate();
                }
            }

            // Inserting new ones
            for (Long roleUid : params.getRolesUid()) {
                if (!customizationMap.containsKey(roleUid)) {
                    FieldVisibility customization = new FieldVisibility();
                    customization.setField(field);
                    customization.setRole(roleMap.get(roleUid));
                    customization.persist();
                }
            }
        }
    }
}