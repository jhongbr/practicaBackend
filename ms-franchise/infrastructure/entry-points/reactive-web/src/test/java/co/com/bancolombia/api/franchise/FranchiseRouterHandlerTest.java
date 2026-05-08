//package co.com.bancolombia.api.franchise;
//
//import co.com.bancolombia.api.Handler;
//import co.com.bancolombia.api.RouterRest;
//import co.com.bancolombia.model.exception.FranchiseNotFoundException;
//import co.com.bancolombia.model.franchise.Franchise;
//import co.com.bancolombia.usecase.branch.BranchUseCase;
//import co.com.bancolombia.usecase.franchise.FranchiseUseCase;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.http.MediaType;
//import org.springframework.mock.web.reactive.function.server.MockServerRequest;
//import org.springframework.test.web.reactive.server.WebTestClient;
//import org.springframework.web.reactive.function.server.RouterFunction;
//import org.springframework.web.reactive.function.server.ServerResponse;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//import reactor.test.StepVerifier;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.eq;
//import static org.mockito.Mockito.mock;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//class FranchiseRouterHandlerTest {
//
//    private FranchiseUseCase franchiseUseCase;
//    private Handler franchiseHandler;
//    private WebTestClient webTestClient;
//
//    @BeforeEach
//    void setUp() {
//        franchiseUseCase = mock(FranchiseUseCase.class);
//        franchiseHandler = new Handler(franchiseUseCase, new BranchUseCase(null, null), null);
//        RouterFunction<ServerResponse> routes = new RouterRest().routerFunction(franchiseHandler);
//        webTestClient = WebTestClient.bindToRouterFunction(routes).build();
//    }
//
//    @Test
//    void shouldCreateFranchise() {
//        Franchise saved = Franchise.builder().id(1L).name("Franchise A").build();
//        when(franchiseUseCase.createFranchise(any(Franchise.class))).thenReturn(Mono.just(saved));
//
//        webTestClient.post()
//                .uri("/api/v1/franchises")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(Franchise.builder().name("Franchise A").build())
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody()
//                .jsonPath("$.id").isEqualTo(1)
//                .jsonPath("$.name").isEqualTo("Franchise A");
//
//        verify(franchiseUseCase).createFranchise(any(Franchise.class));
//    }
//
//    @Test
//    void shouldFindFranchiseById() {
//        Franchise found = Franchise.builder().id(2L).name("Franchise B").build();
//        when(franchiseUseCase.findFranchiseById(2L)).thenReturn(Mono.just(found));
//
//        webTestClient.get()
//                .uri("/api/v1/franchises/2")
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody()
//                .jsonPath("$.id").isEqualTo(2)
//                .jsonPath("$.name").isEqualTo("Franchise B");
//
//        verify(franchiseUseCase).findFranchiseById(2L);
//    }
//
//    @Test
//    void shouldFindAllFranchises() {
//        Franchise first = Franchise.builder().id(1L).name("Franchise A").build();
//        Franchise second = Franchise.builder().id(2L).name("Franchise B").build();
//        when(franchiseUseCase.findAllFranchises()).thenReturn(Flux.just(first, second));
//
//        webTestClient.get()
//                .uri("/api/v1/franchises")
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody()
//                .jsonPath("$[0].id").isEqualTo(1)
//                .jsonPath("$[1].id").isEqualTo(2);
//
//        verify(franchiseUseCase).findAllFranchises();
//    }
//
//    @Test
//    void shouldUpdateFranchiseName() {
//        Franchise updated = Franchise.builder().id(3L).name("Franchise C").build();
//        when(franchiseUseCase.updateFranchise(eq(3L), eq("Franchise C"))).thenReturn(Mono.just(updated));
//
//        webTestClient.put()
//                .uri("/api/v1/franchises/3/name")
//                .contentType(MediaType.APPLICATION_JSON)
//                .bodyValue(Franchise.builder().name("Franchise C").build())
//                .exchange()
//                .expectStatus().isOk()
//                .expectBody()
//                .jsonPath("$.id").isEqualTo(3)
//                .jsonPath("$.name").isEqualTo("Franchise C");
//
//        verify(franchiseUseCase).updateFranchise(3L, "Franchise C");
//    }
//
//    @Test
//    void shouldDeleteFranchise() {
//        when(franchiseUseCase.deleteFranchiseById(4L)).thenReturn(Mono.just(Franchise.builder().id(4L).name("X").build()));
//
//        webTestClient.delete()
//                .uri("/api/v1/franchises/4")
//                .exchange()
//                .expectStatus().isNoContent();
//
//        verify(franchiseUseCase).deleteFranchiseById(4L);
//    }
//
//    @Test
//    void shouldValidateNameOnCreate() {
//        MockServerRequest request = MockServerRequest.builder()
//                .body(Mono.just(Franchise.builder().name("   ").build()));
//
//        StepVerifier.create(franchiseHandler.createFranchise(request))
//                .expectErrorSatisfies(error -> {
//                    assert error instanceof IllegalArgumentException;
//                    assert error.getMessage().contains("name");
//                })
//                .verify();
//    }
//
//    @Test
//    void shouldPropagateNotFoundErrorOnFindById() {
//        MockServerRequest request = MockServerRequest.builder()
//                .pathVariable("id", "99")
//                .build();
//        when(franchiseUseCase.findFranchiseById(99L)).thenReturn(Mono.error(new FranchiseNotFoundException(99L)));
//
//        StepVerifier.create(franchiseHandler.findById(request))
//                .expectError(FranchiseNotFoundException.class)
//                .verify();
//    }
//}
//
