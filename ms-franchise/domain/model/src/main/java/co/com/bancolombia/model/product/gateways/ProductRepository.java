package co.com.bancolombia.model.product.gateways;

import co.com.bancolombia.model.product.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepository {

    Mono<Product> saveProduct(Product product);
    Mono<Product> findById(Long id);
    Flux<Product> findAll();
    Mono<Product> update(Product product);
    Mono<Void> deleteById(Long id);
    Flux<Product> findTopStockProductByBranch(Long branchId);

}
