package co.com.bancolombia.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({

        // ========================= FRANCHISES =========================

        @RouterOperation(
            path = "/api/v1/franchises",
            method = RequestMethod.POST,
            beanClass = Handler.class,
            beanMethod = "createFranchise",
            operation = @Operation(
                tags = {"Franchises"},
                operationId = "createFranchise",
                summary = "Create a new franchise",
                description = "Creates a new franchise with the provided details.",

                requestBody = @RequestBody(
                    required = true,
                    description = "Franchise information",
                    content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                            value = """
                                        {
                                            "name": "Franchise 1"
                                        }
                                    """
                        )
                    )
                ),

                responses = {
                    @ApiResponse(
                        responseCode = "201",
                        description = "Franchise created successfully"
                    ),
                    @ApiResponse(
                        responseCode = "400",
                        description = "Invalid request"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/franchises/{id}",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findById",
            operation = @Operation(
                tags = {"Franchises"},
                operationId = "findFranchiseById",
                summary = "Find a franchise by ID",
                description = "Retrieves a franchise by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the franchise to be retrieved",
                        required = true,
                        example = "1"
                    )
                },

                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Franchise retrieved successfully"
                    ),
                    @ApiResponse(
                        responseCode = "404",
                        description = "Franchise not found"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/franchises",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findAll",
            operation = @Operation(
                tags = {"Franchises"},
                operationId = "findAllFranchises",
                summary = "Find all franchises",
                description = "Retrieves a list of all franchises.",

                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Franchises retrieved successfully"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/franchises/{id}/name",
            method = RequestMethod.PUT,
            beanClass = Handler.class,
            beanMethod = "updateName",
            operation = @Operation(
                tags = {"Franchises"},
                operationId = "updateFranchiseName",
                summary = "Update franchise name",
                description = "Updates the name of a franchise identified by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the franchise to be updated",
                        required = true,
                        example = "1"
                    )
                },

                requestBody = @RequestBody(
                    required = true,
                    description = "New franchise name",
                    content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                            value = """
                                      {
                                        "name": "Updated Franchise"
                                      }
                                    """
                        )
                    )
                ),

                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Franchise updated successfully"
                    ),
                    @ApiResponse(
                        responseCode = "404",
                        description = "Franchise not found"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/franchises/{id}",
            method = RequestMethod.DELETE,
            beanClass = Handler.class,
            beanMethod = "deleteFranchise",
            operation = @Operation(
                tags = {"Franchises"},
                operationId = "deleteFranchise",
                summary = "Delete a franchise",
                description = "Deletes a franchise identified by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the franchise to be deleted",
                        required = true,
                        example = "1"
                    )
                },

                responses = {
                    @ApiResponse(
                        responseCode = "200",
                        description = "Franchise deleted successfully"
                    ),
                    @ApiResponse(
                        responseCode = "404",
                        description = "Franchise not found"
                    )
                }
            )
        ),

        // ========================= BRANCHES =========================

        @RouterOperation(
            path = "/api/v1/franchises/{franchiseId}/branches",
            method = RequestMethod.POST,
            beanClass = Handler.class,
            beanMethod = "createBranch",
            operation = @Operation(
                tags = {"Branches"},
                operationId = "createBranch",
                summary = "Create a new branch",
                description = "Creates a new branch associated with a franchise.",

                parameters = {
                    @Parameter(
                        name = "franchiseId",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the franchise",
                        required = true,
                        example = "1"
                    )
                },

                requestBody = @RequestBody(
                    required = true,
                    description = "Branch information",
                    content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                            value = """
                                        {
                                            "branchName": "Branch 1"
                                        }
                                    """
                        )
                    )
                ),

                responses = {
                    @ApiResponse(
                        responseCode = "201",
                        description = "Branch created successfully"
                    ),
                    @ApiResponse(
                        responseCode = "400",
                        description = "Invalid request"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/branches",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findAllBranches",
            operation = @Operation(
                tags = {"Branches"},
                operationId = "findAllBranches",
                summary = "Find all branches",
                description = "Retrieves a list of all branches."
            )
        ),

        @RouterOperation(
            path = "/api/v1/branches/{id}",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findBranchById",
            operation = @Operation(
                tags = {"Branches"},
                operationId = "findBranchById",
                summary = "Find a branch by ID",
                description = "Retrieves a branch by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the branch to be retrieved",
                        required = true,
                        example = "1"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/branches/{id}/name",
            method = RequestMethod.PUT,
            beanClass = Handler.class,
            beanMethod = "updateBranch",
            operation = @Operation(
                tags = {"Branches"},
                operationId = "updateBranchName",
                summary = "Update branch name",
                description = "Updates the name of a branch identified by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the branch to be updated",
                        required = true,
                        example = "1"
                    )
                },

                requestBody = @RequestBody(
                    required = true,
                    description = "New branch name",
                    content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                            value = """
                                        {
                                            "branchName": "Updated Branch"
                                        }
                                     """
                        )
                    )
                )
            )
        ),

        @RouterOperation(
            path = "/api/v1/branches/{id}",
            method = RequestMethod.DELETE,
            beanClass = Handler.class,
            beanMethod = "deleteBranch",
            operation = @Operation(
                tags = {"Branches"},
                operationId = "deleteBranch",
                summary = "Delete a branch",
                description = "Deletes a branch identified by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the branch to be deleted",
                        required = true,
                        example = "1"
                    )
                }
            )
        ),

        // ========================= PRODUCTS =========================

        @RouterOperation(
            path = "/api/v1/branches/{branchId}/products",
            method = RequestMethod.POST,
            beanClass = Handler.class,
            beanMethod = "createProduct",
            operation = @Operation(
                tags = {"Products"},
                operationId = "createProduct",
                summary = "Create a new product",
                description = "Creates a new product under a specific branch.",

                parameters = {
                    @Parameter(
                        name = "branchId",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the branch",
                        required = true,
                        example = "1"
                    )
                },

                requestBody = @RequestBody(
                    required = true,
                    description = "Product information",
                    content = @Content(
                        mediaType = "application/json",
                        examples = @ExampleObject(
                            value = """
                                        {
                                             "productName": "Product 1",
                                             "stock": 100
                                        }
                                    """
                        )
                    )
                ),

                responses = {
                    @ApiResponse(
                        responseCode = "201",
                        description = "Product created successfully"
                    ),
                    @ApiResponse(
                        responseCode = "400",
                        description = "Invalid request"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/products",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findAllProducts",
            operation = @Operation(
                tags = {"Products"},
                operationId = "findAllProducts",
                summary = "Find all products",
                description = "Retrieves a list of all products across all branches."
            )
        ),

        @RouterOperation(
            path = "/api/v1/products/{id}",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findProductById",
            operation = @Operation(
                tags = {"Products"},
                operationId = "findProductById",
                summary = "Find a product by ID",
                description = "Retrieves a product by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the product to be retrieved",
                        required = true,
                        example = "1"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/branches/{id}/products/top-stock",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "findTopStockProductBranch",
            operation = @Operation(
                tags = {"Products"},
                operationId = "findTopStockProductBranch",
                summary = "Find top stock product in a branch",
                description = "Retrieves the product with the highest stock in a specific branch.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the branch",
                        required = true,
                        example = "1"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/products/{id}",
            method = RequestMethod.PUT,
            beanClass = Handler.class,
            beanMethod = "updateProduct",
            operation = @Operation(
                tags = {"Products"},
                operationId = "updateProduct",
                summary = "Update a product",
                description = "Updates the details of a product identified by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the product to be updated",
                        required = true,
                        example = "1"
                    )
                }
            )
        ),

        @RouterOperation(
            path = "/api/v1/products/{id}",
            method = RequestMethod.DELETE,
            beanClass = Handler.class,
            beanMethod = "deleteProduct",
            operation = @Operation(
                tags = {"Products"},
                operationId = "deleteProduct",
                summary = "Delete a product",
                description = "Deletes a product identified by its unique identifier.",

                parameters = {
                    @Parameter(
                        name = "id",
                        in = ParameterIn.PATH,
                        description = "The unique identifier of the product to be deleted",
                        required = true,
                        example = "1"
                    )
                }
            )
        )
    })

    public RouterFunction<ServerResponse> routerFunction(Handler handler) {

        return route(
            POST("/api/v1/franchises"), handler::createFranchise)

            .andRoute(GET("/api/v1/franchises/{id}"), handler::findById)
            .andRoute(GET("/api/v1/franchises"), handler::findAll)
            .andRoute(PUT("/api/v1/franchises/{id}/name"), handler::updateName)
            .andRoute(DELETE("/api/v1/franchises/{id}"), handler::deleteFranchise)

            .andRoute(POST("/api/v1/franchises/{franchiseId}/branches"), handler::createBranch)
            .andRoute(GET("/api/v1/branches"), handler::findAllBranches)
            .andRoute(GET("/api/v1/branches/{id}"), handler::findBranchById)
            .andRoute(PUT("/api/v1/branches/{id}/name"), handler::updateBranch)
            .andRoute(DELETE("/api/v1/branches/{id}"), handler::deleteBranch)

            .andRoute(POST("/api/v1/branches/{branchId}/products"), handler::createProduct)
            .andRoute(GET("/api/v1/products"), handler::findAllProducts)
            .andRoute(GET("/api/v1/products/{id}"), handler::findProductById)
            .andRoute(GET("/api/v1/branches/{id}/products/top-stock"), handler::findTopStockProductBranch)
            .andRoute(PUT("/api/v1/products/{id}"), handler::updateProduct)
            .andRoute(DELETE("/api/v1/products/{id}"), handler::deleteProduct);
    }
}