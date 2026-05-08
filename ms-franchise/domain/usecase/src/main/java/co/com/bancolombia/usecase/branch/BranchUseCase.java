package co.com.bancolombia.usecase.branch;

import co.com.bancolombia.model.branch.Branch;
import co.com.bancolombia.model.branch.gateways.BranchRepository;
import co.com.bancolombia.model.exception.BranchNotFoundException;
import co.com.bancolombia.model.exception.FranchiseNotFoundException;
import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class BranchUseCase {

    private final BranchRepository branchRepository;
    private final FranchiseRepository  franchiseRepository;

    public Mono<Branch> createBranch(Branch branch) {
        return franchiseRepository.findFrachiseById(branch.getFranchiseId())
                .switchIfEmpty(Mono.error(new FranchiseNotFoundException(branch.getFranchiseId())))
                .flatMap(franchise -> branchRepository.saveBranch(branch));
    }

    public Mono<Branch> updateBranch(Long id, String branchName){
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(id)))
                .map(branch -> branch.toBuilder()
                                .branchName(branchName)
                                .build())
                .flatMap(branchRepository::update);
    }

    public Mono<Branch> findBranchById(Long id) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(id)));
    }

    public Flux<Branch> findAll() {
        return branchRepository.findAll();
    }

    public Mono<Void> deleteBranch(Long id) {
        return branchRepository.findById(id)
                .switchIfEmpty(Mono.error(new BranchNotFoundException(id)))
                .flatMap(branch -> branchRepository.deleteById(id));
    }
    
}
