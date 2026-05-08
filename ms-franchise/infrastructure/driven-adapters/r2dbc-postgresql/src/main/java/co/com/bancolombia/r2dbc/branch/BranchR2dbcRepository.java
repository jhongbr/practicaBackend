package co.com.bancolombia.r2dbc.branch;

import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface BranchR2dbcRepository extends ReactiveCrudRepository<BranchEntity, Long>,
        ReactiveQueryByExampleExecutor<BranchEntity> {

    Flux<BranchEntity> findByFranchiseId(Long franchiseId);
}
