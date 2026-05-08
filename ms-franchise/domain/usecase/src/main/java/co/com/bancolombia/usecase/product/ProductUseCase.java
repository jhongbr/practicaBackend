package co.com.bancolombia.usecase.product;

import co.com.bancolombia.model.branch.gateways.BranchRepository;
import co.com.bancolombia.model.events.ProductCreatedEvent;
import co.com.bancolombia.model.events.gateways.SqsPublisherPort;
import co.com.bancolombia.model.exception.BranchNotFoundException;
import co.com.bancolombia.model.exception.BusinessException;
import co.com.bancolombia.model.exception.ProductNotFoundException;
import co.com.bancolombia.model.product.Product;
import co.com.bancolombia.model.product.gateways.ProductRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.UUID;

@RequiredArgsConstructor
public class ProductUseCase {

    private final ProductRepository productRepository;
    private final BranchRepository branchRepository;
    private final SqsPublisherPort sqsPublisherPort;

    public Mono<Product> createProduct(Product product) {
        return branchRepository.findById(product.getBranchId())
                .switchIfEmpty(Mono.error(new BranchNotFoundException(product.getBranchId())))
                .flatMap(branch -> productRepository.saveProduct(product)
                        .flatMap(savedProduct -> {
                            ProductCreatedEvent event = ProductCreatedEvent.builder()
                                    .eventId(UUID.randomUUID())
                                    .branchName(branch.getBranchName())
                                    .productId(savedProduct.getId())
                                    .branchId(savedProduct.getBranchId())
                                    .franchiseId(branch.getFranchiseId())
                                    .productName(savedProduct.getName())
                                    .stock(savedProduct.getStock())
                                    .createdAt(Instant.now())
                                    .build();
                            return sqsPublisherPort.eventCreateProduct(event)
                                    .onErrorResume(ex -> productRepository.deleteById(savedProduct.getId())
                                            .then(Mono.error(new BusinessException("Failed to publish product creation event")))
                                    )
                                    .thenReturn(savedProduct);
                        })
                )
                ;
    }

    public Mono<Product> updateProduct(Long id, String name, Integer stock) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(id)))
                .map(product -> product.toBuilder()
                                .name(name !=  null ? name : product.getName())
                                .stock(stock !=   null ? stock : product.getStock())
                                .build())
                .flatMap(productRepository::update);
    }

    public Mono<Product> findProductById(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(id)));
    }

    public Flux<Product> findAllProducts() {
        return productRepository.findAll();
    }

    public Mono<Void> deleteProductById(Long id) {
        return productRepository.findById(id)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(id)))
                .flatMap(product -> productRepository.deleteById(id));
    }

    public Flux<Product> findTopStockProductBranch(Long branchId) {
        return productRepository.findTopStockProductByBranch(branchId);
    }

}
