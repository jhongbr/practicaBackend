package co.com.bancolombia.r2dbc.product;

import co.com.bancolombia.model.product.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {


    Product toDomain(ProductEntity entity);
    ProductEntity toEntity(Product domain);
}
