package co.com.bancolombia.usecase.franchise;

import co.com.bancolombia.model.exception.FranchiseNotFoundException;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class FranchiseUseCase {

    private final FranchiseRepository franchiseRepository;

    public Mono<Franchise> createFranchise(Franchise franchise){
        return franchiseRepository.saveFranchise(franchise);
    }

    public Mono<Franchise> findFranchiseById(Long id){
        return franchiseRepository.findFrachiseById(id)
                .switchIfEmpty(
                        Mono.error(new FranchiseNotFoundException(id)));
    }

    public Flux<Franchise> findAllFranchises(){
        return franchiseRepository.findAllFranchise();
    }

    public Mono<Franchise> updateFranchise(Long id, String name){
        return franchiseRepository.findFrachiseById(id)
                .switchIfEmpty(Mono.error(
                        new FranchiseNotFoundException(id)))
                .map(franchise -> franchise.toBuilder()
                                .name(name)
                                .build())
                .flatMap(franchiseRepository::updateFranchise);
    }

    public Mono<Void> deleteFranchiseById(Long id){
        return franchiseRepository.findFrachiseById(id)
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(id)))
                .flatMap(franchise -> franchiseRepository.deleteFranchiseById(id));
    }
}
