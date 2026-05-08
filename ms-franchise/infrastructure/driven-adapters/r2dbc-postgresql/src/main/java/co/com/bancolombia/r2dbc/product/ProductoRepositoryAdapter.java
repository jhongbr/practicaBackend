package co.com.bancolombia.r2dbc.product;

import co.com.bancolombia.model.exception.DatabaseConnectionException;
import co.com.bancolombia.model.product.Product;
import co.com.bancolombia.model.product.gateways.ProductRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import io.r2dbc.spi.R2dbcException;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Repository
public class ProductoRepositoryAdapter extends ReactiveAdapterOperations <Product, ProductEntity, Long, ProductR2dbcRepository >
    implements ProductRepository {

    public final ProductMapper productMapper;

    public ProductoRepositoryAdapter(ProductR2dbcRepository repository, ProductMapper productMapper, ObjectMapper mapper) {
        super(repository, mapper, d -> productMapper.toDomain(d));
        this.productMapper = productMapper;
    }


    @Override
    public Mono<Product> saveProduct(Product product) {
        ProductEntity data = productMapper.toEntity(product);
        return repository.save(data)
                .map(productMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())
                ;
    }

    @Override
    public Flux<Product> findAll() {
        return repository.findAll()
                .map(productMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException()
                );
    }

    @Override
    public Mono<Product> findById(Long id) {
        return repository.findById(id)
                .map(productMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException()
                );
    }

    @Override
    public Mono<Product> update(Product product) {
        ProductEntity data = productMapper.toEntity(product);
        return repository.save(data)
                .map(productMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())
                ;
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }

    @Override
    public Flux<Product> findTopStockProductByBranch(Long branchId) {
        return repository.findTopStockProductByBranch(branchId)
                .map(productMapper::toDomain);
    }


}
