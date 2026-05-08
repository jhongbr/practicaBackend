package co.com.bancolombia.r2dbc.product;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ProductR2dbcRepository extends ReactiveCrudRepository<ProductEntity, Long>,
        ReactiveQueryByExampleExecutor<ProductEntity>{


    @Query("""
        SELECT p.* 
        FROM product p 
        INNER JOIN(
            SELECT branch_id,
                MAX(stock) as max_stock
            FROM product
            WHERE branch_id IN(
                SELECT id 
                FROM branch 
                WHERE franchise_id = :franchiseId
            )
            GROUP BY branch_id
        ) max_p ON p.branch_id = max_p.branch_id AND p.stock = max_p.max_stock
""")
    Flux<ProductEntity> findTopStockProductByBranch(Long branchId);

}
