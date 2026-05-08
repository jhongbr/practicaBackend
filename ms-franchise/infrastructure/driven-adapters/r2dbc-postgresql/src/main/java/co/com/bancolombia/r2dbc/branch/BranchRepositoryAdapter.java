package co.com.bancolombia.r2dbc.branch;

import co.com.bancolombia.model.branch.Branch;
import co.com.bancolombia.model.branch.gateways.BranchRepository;
import co.com.bancolombia.model.exception.DatabaseConnectionException;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import io.r2dbc.spi.R2dbcException;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Repository
public class BranchRepositoryAdapter extends ReactiveAdapterOperations<Branch, BranchEntity, Long, BranchR2dbcRepository> implements BranchRepository {

    private final BranchMapper branchMapper;

    public BranchRepositoryAdapter(BranchR2dbcRepository repository, BranchMapper branchMapper, ObjectMapper mapper) {
        super(repository, mapper, d -> branchMapper.toDomain(d));
        this.branchMapper = branchMapper;
    }

    @Override
    public Mono<Branch> saveBranch(Branch branch) {
        BranchEntity data = branchMapper.toEntity(branch);
        return repository.save(data)
                .map(branchMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException());
    }

    @Override
    public Flux<Branch> findAll() {
        return repository.findAll()
                .map(branchMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException()
                );
    }

    @Override
    public Mono<Branch> findById(Long id) {
        return repository.findById(id)
                .map(branchMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())
                ;
    }

    @Override
    public Mono<Branch> update(Branch branch) {
        BranchEntity data = branchMapper.toEntity(branch);
        return repository.save(data)
                .map(branchMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException());
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id)
                .onErrorMap(R2dbcException.class, e -> null);
    }
}
