package co.com.bancolombia.sqs.listener;

import co.com.bancolombia.model.auditevent.AuditEvent;
import co.com.bancolombia.usecase.auditevent.AuditEventUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.model.Message;

import java.util.function.Function;

@Log4j2
@Service
@RequiredArgsConstructor
public class SQSProcessor implements Function<Message, Mono<Void>> {

    private final AuditEventUseCase auditEventUseCase;
    private final ObjectMapper objectMapper;


    @Override
    public Mono<Void> apply(Message message) {

        return Mono.fromCallable(() -> objectMapper.readValue(message.body(), AuditEvent.class))
                .flatMap(auditEventUseCase::save)
                .doOnError(e -> log.error("Error processing message: " + e.getMessage()))
                .then();
    }
}
