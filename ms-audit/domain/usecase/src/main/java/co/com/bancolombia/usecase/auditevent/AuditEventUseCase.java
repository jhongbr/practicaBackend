package co.com.bancolombia.usecase.auditevent;

import co.com.bancolombia.model.auditevent.AuditEvent;
import co.com.bancolombia.model.auditevent.gateways.AuditEventRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;

@RequiredArgsConstructor
public class AuditEventUseCase {

    private final AuditEventRepository auditEventRepository;

    public Mono<Void> save(AuditEvent auditEvent) {
        AuditEvent auditEventToSave = auditEvent.toBuilder()
                .createdAt(Instant.now())
                .build();
        return auditEventRepository.saveAuditEvent(auditEventToSave);
    }

    public Flux<AuditEvent> findEvents(String franchiseId, String branchId) {
        return auditEventRepository.findAuditEventFilter(franchiseId, branchId);
    }
}
