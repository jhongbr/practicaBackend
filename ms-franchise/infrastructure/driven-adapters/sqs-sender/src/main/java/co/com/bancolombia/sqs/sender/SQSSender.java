package co.com.bancolombia.sqs.sender;

import co.com.bancolombia.model.events.ProductCreatedEvent;
import co.com.bancolombia.model.events.gateways.SqsPublisherPort;
import co.com.bancolombia.sqs.sender.config.SQSSenderProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
@Log4j2
@RequiredArgsConstructor
public class SQSSender implements SqsPublisherPort {

    private final SQSSenderProperties properties;
    private final SqsAsyncClient client;
    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> eventCreateProduct(ProductCreatedEvent event) {

        return Mono.fromCallable(() -> objectMapper.writeValueAsString(event))
                .flatMap(json -> Mono.fromFuture(client.sendMessage(
                        SendMessageRequest.builder()
                                .queueUrl(properties.queueUrl())
                                .messageBody(json)
                                .build())))
                .doOnSuccess(response -> log.info("Message sent to SQS with id: {}", response.messageId()))
                .doOnError(e -> log.error("Error sending message to SQS: {}", e.getMessage()))
                .then();
    }


}
