package co.com.bancolombia.model.branch.gateways;

import co.com.bancolombia.model.branch.Branch;
import co.com.bancolombia.model.product.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface BranchRepository {

    Mono<Branch> saveBranch(Branch branch);

    Mono<Branch> findById(Long id);

    Flux<Branch> findAll();

    Mono<Branch> update(Branch branch);

    Mono<Void> deleteById(Long id);
}