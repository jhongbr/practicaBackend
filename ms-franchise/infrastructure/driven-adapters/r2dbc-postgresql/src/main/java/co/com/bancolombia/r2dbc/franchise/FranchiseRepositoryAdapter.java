package co.com.bancolombia.r2dbc.franchise;

import co.com.bancolombia.model.exception.DatabaseConnectionException;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
import co.com.bancolombia.r2dbc.helper.ReactiveAdapterOperations;
import io.r2dbc.spi.R2dbcException;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;


@Repository
public class FranchiseRepositoryAdapter extends ReactiveAdapterOperations <Franchise, FranchiseEntity, Long, FranchiseR2dbcRespository>
        implements FranchiseRepository {

    private final FranchiseMapper franchiseMapper;

    public FranchiseRepositoryAdapter(FranchiseR2dbcRespository repository, FranchiseMapper franchiseMapper, ObjectMapper mapper) {
        super(repository, mapper, d -> franchiseMapper.toDomain(d));
        this.franchiseMapper = franchiseMapper;
    }


    @Override
    public Mono<Franchise> saveFranchise(Franchise franchise) {
        FranchiseEntity data = franchiseMapper.toEntity(franchise);
        return repository.save(data)
                .map(franchiseMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())
                ;
    }

    @Override
    public Flux<Franchise> findAllFranchise() {
        return repository.findAll()
                .map(franchiseMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException()
                );
    }

    @Override
    public Mono<Franchise> findFrachiseById(Long id) {
        return repository.findById(id)
                .map(franchiseMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())

                ;
    }


    @Override
    public Mono<Franchise> updateFranchise(Franchise franchise){
        FranchiseEntity data = franchiseMapper.toEntity(franchise);
        return repository.save(data)
                .map(franchiseMapper::toDomain)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())
                ;

    }

    @Override
    public Mono<Void> deleteFranchiseById(Long id){
        return repository.deleteById(id)
                .onErrorMap(R2dbcException.class, e -> new DatabaseConnectionException())
                ;
    }
}
