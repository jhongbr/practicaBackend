package co.com.bancolombia.model.franchise.gateways;

import co.com.bancolombia.model.franchise.Franchise;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FranchiseRepository {

    Mono<Franchise> saveFranchise(Franchise franchise);
    Mono<Franchise> findFrachiseById(Long id);
    Flux<Franchise> findAllFranchise();
    Mono<Franchise> updateFranchise(Franchise franchise);
    Mono<Void> deleteFranchiseById(Long id);

}
