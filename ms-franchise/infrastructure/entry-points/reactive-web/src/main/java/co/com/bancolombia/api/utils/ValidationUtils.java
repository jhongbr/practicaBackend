package co.com.bancolombia.api.utils;

import co.com.bancolombia.model.branch.Branch;
import co.com.bancolombia.model.product.Product;
import reactor.core.publisher.Mono;

public class ValidationUtils {

    private ValidationUtils() {} //se hace porque es una clase que tiene solo metodos staticos

    public static  boolean IsValidateName(String name) {
        return name != null && !name.trim().isEmpty();
    }


    public static Mono<Branch> validateFranchiseId(Branch branch) {
        if (branch.getFranchiseId() == null) {
            return Mono.error(new IllegalArgumentException(ErrorMenssages.FRANCHISE_ID_REQUIRED));
        }
        return Mono.just(branch);
    }

    public static Mono<Product> validateBranchId(Product product) {
        if (product.getBranchId() == null) {
            return Mono.error(new IllegalArgumentException(ErrorMenssages.BRANCH_ID_REQUIRED));
        }
        return Mono.just(product);
    }

    public static Mono<Product> validateStock(Product product) {
        if (product.getStock() == null || product.getStock() <= 0) {
            return Mono.error(new IllegalArgumentException(ErrorMenssages.PRODUCT_STOCK_INVALID));
        }
        return Mono.just(product);
    }

    public static Mono<Long> validateId(String id) {
        try {
            Long parsedId = Long.parseLong(id);
            if(parsedId <= 0) {
                return Mono.error(new IllegalArgumentException(ErrorMenssages.ID_INVALID));
            }
        } catch (NumberFormatException e) {
            return Mono.error(new IllegalArgumentException(ErrorMenssages.ID_INVALID));
        }
        return Mono.just(Long.parseLong(id));
    }


}
