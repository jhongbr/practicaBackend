package co.com.bancolombia.model.events.gateways;

import co.com.bancolombia.model.events.ProductCreatedEvent;
import reactor.core.publisher.Mono;

public interface SqsPublisherPort {

    Mono<Void> eventCreateProduct(ProductCreatedEvent event);
}
