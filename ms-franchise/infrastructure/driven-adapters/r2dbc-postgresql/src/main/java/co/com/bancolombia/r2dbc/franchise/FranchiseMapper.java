package co.com.bancolombia.r2dbc.franchise;

import co.com.bancolombia.model.franchise.Franchise;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FranchiseMapper {

    Franchise toDomain(FranchiseEntity entity);
    FranchiseEntity toEntity(Franchise franchise);
}
