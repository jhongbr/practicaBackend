package co.com.bancolombia.model.auditevent.gateways;

import co.com.bancolombia.model.auditevent.AuditEvent;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;

public interface AuditEventRepository {

    Mono<Void> saveAuditEvent(AuditEvent auditEvent);

    Flux<AuditEvent> findAuditEventFilter(String franchiseId, String branchId);

}
