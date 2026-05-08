package co.com.bancolombia.api;

import co.com.bancolombia.api.utils.ErrorMessages;
import co.com.bancolombia.api.utils.ValidationUtils;
import co.com.bancolombia.model.auditevent.AuditEvent;
import co.com.bancolombia.usecase.auditevent.AuditEventUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.time.Instant;

@Component
@RequiredArgsConstructor
public class Handler {

    private final AuditEventUseCase auditEventUseCase;

    public Mono<ServerResponse> getAuditHistory(ServerRequest request) {
        String franchiseId = request.queryParam("franchiseId").orElse(null);
        String branchId = request.queryParam("branchId").orElse(null);

        if(franchiseId != null) ValidationUtils.validateFranchiseId(franchiseId);
        if(branchId != null) ValidationUtils.validateBranchId(branchId);

        return ServerResponse.ok()
                    .body(auditEventUseCase.findEvents(franchiseId, branchId), AuditEvent.class);
    }
}
