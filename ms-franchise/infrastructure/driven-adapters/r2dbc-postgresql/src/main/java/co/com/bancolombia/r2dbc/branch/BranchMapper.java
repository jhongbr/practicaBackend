package co.com.bancolombia.r2dbc.branch;

import co.com.bancolombia.model.branch.Branch;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BranchMapper {

    @Mapping(target = "branchName", source = "name")
    Branch toDomain(BranchEntity entity);

    @Mapping(target = "name", source = "branchName")
    BranchEntity toEntity(Branch domain);
}
