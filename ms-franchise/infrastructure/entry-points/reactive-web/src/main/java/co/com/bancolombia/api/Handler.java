package co.com.bancolombia.api;

import co.com.bancolombia.api.utils.ErrorMenssages;
import co.com.bancolombia.api.utils.ValidationUtils;
import co.com.bancolombia.model.branch.Branch;
import co.com.bancolombia.model.franchise.Franchise;
import co.com.bancolombia.model.product.Product;
import co.com.bancolombia.usecase.branch.BranchUseCase;
import co.com.bancolombia.usecase.franchise.FranchiseUseCase;
import co.com.bancolombia.usecase.product.ProductUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private final FranchiseUseCase franchiseUseCase;
    private final BranchUseCase branchUseCase;
    private final ProductUseCase productUseCase;

    //POST /api/v1/franchises
    public Mono<ServerResponse> createFranchise(ServerRequest request) {
        return request.bodyToMono(Franchise.class)
                .flatMap(franchise -> Mono.just(franchise))
                        .filter(f -> ValidationUtils.IsValidateName(f.getName()))
                        .switchIfEmpty(Mono.error(new IllegalArgumentException(ErrorMenssages.NAME_REQUIRED)))
                .flatMap(franchiseUseCase::createFranchise)
                .flatMap(franchise -> ServerResponse
                        .ok()
                        .bodyValue(franchise))
                ;
    }

    // GET /api/v1/franchises/{id}
    public Mono<ServerResponse> findById(ServerRequest request) {
        Long id = Long.parseLong(request.pathVariable("id"));
        return franchiseUseCase.findFranchiseById(id)
                .flatMap(franchise -> ServerResponse
                        .ok()
                        .bodyValue(franchise))
                .onErrorResume(Exception.class, Mono::error);
    }

    // GET /api/v1/franchises
    public Mono<ServerResponse> findAll(ServerRequest request) {
        return ServerResponse
                .ok()
                .body(franchiseUseCase.findAllFranchises(), Franchise.class);
    }

    // PUT /api/v1/franchises/{id}/name
    public Mono<ServerResponse> updateName(ServerRequest request) {
        Long id = Long.parseLong(request.pathVariable("id"));
        return request.bodyToMono(Franchise.class)
                .flatMap(franchise -> Mono.just(franchise))
                        .filter(f -> ValidationUtils.IsValidateName(f.getName()))
                        .switchIfEmpty(Mono.error(new IllegalArgumentException(ErrorMenssages.NAME_REQUIRED)))
                .flatMap(franchise -> franchiseUseCase
                        .updateFranchise(id, franchise.getName()))
                .flatMap(franchise -> ServerResponse
                        .ok()
                        .bodyValue(franchise))
                ;
    }

    //DELETE /api/v1/franchises/{id}
    public Mono<ServerResponse> deleteFranchise(ServerRequest request) {
        return ValidationUtils.validateId(request.pathVariable("id"))
                .flatMap(franchiseUseCase::deleteFranchiseById)
                .then(ServerResponse.noContent().build())
                ;
    }

    //POST /api/v1/franchises/{franchiseId}/branches
    public Mono<ServerResponse> createBranch(ServerRequest request) {
        return ValidationUtils.validateId(request.pathVariable("franchiseId"))

                .flatMap(franchiseId -> request.bodyToMono(Branch.class)
                        .map(branch -> branch.toBuilder()
                                .franchiseId(Long.parseLong(request.pathVariable("franchiseId")))
                                .build())
                        .flatMap(branch -> Mono.just(branch)
                                .filter(b -> ValidationUtils.IsValidateName(b.getBranchName()))
                                .switchIfEmpty(Mono.error(
                                        new IllegalArgumentException(ErrorMenssages.NAME_REQUIRED)
                                )))
                        .flatMap(branchUseCase::createBranch)
                )
                .flatMap(branch -> ServerResponse
                        .ok()
                        .bodyValue(branch));
    }

    //GET /api/v1/branches
    public Mono<ServerResponse> findAllBranches(ServerRequest request) {
        return ServerResponse
                .ok()
                .body(branchUseCase.findAll(), Branch.class);
    }

    //GET /api/v1/branches/{id}
    public Mono<ServerResponse> findBranchById(ServerRequest request) {
        Long id = Long.parseLong(request.pathVariable("id"));
        return branchUseCase.findBranchById(id)
                .flatMap(branch -> ServerResponse
                        .ok()
                        .bodyValue(branch))
                .onErrorResume(Exception.class, Mono::error);
    }

    //PUT /api/v1/branches/{id}/name
    public Mono<ServerResponse> updateBranch(ServerRequest request) {
        Long id = Long.parseLong(request.pathVariable("id"));
        return request.bodyToMono(Branch.class)
                .flatMap(branch -> Mono.just(branch))
                        .filter(b -> ValidationUtils.IsValidateName(b.getBranchName()))
                        .switchIfEmpty(Mono.error(new IllegalArgumentException(ErrorMenssages.NAME_REQUIRED)))
                .flatMap(branch -> branchUseCase
                        .updateBranch(id, branch.getBranchName()))
                .flatMap(branch -> ServerResponse
                        .ok()
                        .bodyValue(branch))
                ;
    }

    //DELETE /api/v1/branches/{id}
    public Mono<ServerResponse> deleteBranch(ServerRequest request) {
        return ValidationUtils.validateId(request.pathVariable("id"))
                .flatMap(branchUseCase::deleteBranch)
                .then(ServerResponse.noContent().build())
                ;
    }

    //POST /api/v1/branches/{branchId}/products
    public Mono<ServerResponse> createProduct(ServerRequest request) {
        return ValidationUtils.validateId(request.pathVariable("branchId"))
                .flatMap(branchId -> request.bodyToMono(Product.class)
                        .map(product -> product.toBuilder()
                                .branchId(Long.parseLong(request.pathVariable("branchId")))
                                .build())
                        .flatMap(product -> Mono.just(product)
                                .filter(p -> ValidationUtils.IsValidateName(p.getName()))
                                .switchIfEmpty(Mono.error(new IllegalArgumentException(ErrorMenssages.NAME_REQUIRED))))
                        .flatMap(ValidationUtils::validateStock)
                        .flatMap(productUseCase :: createProduct))
                .flatMap(product -> ServerResponse
                        .ok()
                        .bodyValue(product));
    }

    //GET /api/v1/products
    public Mono<ServerResponse> findAllProducts(ServerRequest request) {
        return ServerResponse
                .ok()
                .body(productUseCase.findAllProducts(), Product.class);
    }

    //GET /api/v1/products/{id}
    public Mono<ServerResponse> findProductById(ServerRequest request) {
        Long id = Long.parseLong(request.pathVariable("id"));
        return productUseCase.findProductById(id)
                .flatMap(product -> ServerResponse
                        .ok()
                        .bodyValue(product))
                .onErrorResume(Exception.class, Mono::error);
    }

    //GET /api/v1/branches/{id}/products/top-stock
    public Mono<ServerResponse> findTopStockProductBranch(ServerRequest request) {
        Long branchId = Long.parseLong(request.pathVariable("id"));
        return ServerResponse
                .ok()
                .body(productUseCase.findTopStockProductBranch(branchId), Product.class);
    }

    //PUT /api/v1/products/{id}
    public Mono<ServerResponse> updateProduct(ServerRequest request) {
       Long  id = Long.parseLong(request.pathVariable("id"));
       return request.bodyToMono(Product.class)
               .flatMap(product -> productUseCase
                       .updateProduct(id, product.getName(), product.getStock()))
               .flatMap(product -> ServerResponse
                       .ok()
                       .bodyValue(product))
               ;
    }

    //DELETE /api/v1/product/{id}
    public Mono<ServerResponse> deleteProduct(ServerRequest request) {
        return ValidationUtils.validateId(request.pathVariable("id"))
                .flatMap(productUseCase::deleteProductById)
                .then(ServerResponse.noContent().build())
                ;
    }

}
