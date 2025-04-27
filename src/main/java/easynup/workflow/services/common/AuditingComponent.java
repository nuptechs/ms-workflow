package easynup.workflow.services.common;

import cloudsupport.services.BaseComponent;
import cloudsupport.utils.SecurityUtils;
import jakarta.inject.Inject;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AuditingComponent extends BaseComponent {

    @Inject
    private Optional<AuditorAware> auditorAware;

    public String getAuditor() {

        if (auditorAware.isPresent())
            return auditorAware.get().getCurrentAuditor().orElse(null).toString();
        else
            return SecurityUtils.getLogin();
    }
}
