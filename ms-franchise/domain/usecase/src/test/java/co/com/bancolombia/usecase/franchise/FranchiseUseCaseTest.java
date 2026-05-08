//package co.com.bancolombia.usecase.franchise;
//
//import co.com.bancolombia.model.exception.FranchiseNotFoundException;
//import co.com.bancolombia.model.franchise.Franchise;
//import co.com.bancolombia.model.franchise.gateways.FranchiseRepository;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//import reactor.test.StepVerifier;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.argThat;
//import static org.mockito.Mockito.never;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@ExtendWith(MockitoExtension.class)
//class FranchiseUseCaseTest {
//
//    @Mock
//    private FranchiseRepository franchiseRepository;
//
//    @InjectMocks
//    private FranchiseUseCase franchiseUseCase;
//
//    @Test
//    void shouldCreateFranchise() {
//        Franchise franchise = Franchise.builder().name("Franchise A").build();
//        Franchise saved = Franchise.builder().id(1L).name("Franchise A").build();
//
//        when(franchiseRepository.saveFranchise(franchise)).thenReturn(Mono.just(saved));
//
//        StepVerifier.create(franchiseUseCase.createFranchise(franchise))
//                .expectNext(saved)
//                .verifyComplete();
//
//        verify(franchiseRepository).saveFranchise(franchise);
//    }
//
//    @Test
//    void shouldFindFranchiseById() {
//        Franchise found = Franchise.builder().id(7L).name("Franchise B").build();
//        when(franchiseRepository.findFrachiseById(7L)).thenReturn(Mono.just(found));
//
//        StepVerifier.create(franchiseUseCase.findFranchiseById(7L))
//                .expectNext(found)
//                .verifyComplete();
//    }
//
//    @Test
//    void shouldReturnErrorWhenFranchiseByIdDoesNotExist() {
//        when(franchiseRepository.findFrachiseById(77L)).thenReturn(Mono.empty());
//
//        StepVerifier.create(franchiseUseCase.findFranchiseById(77L))
//                .expectErrorSatisfies(error -> {
//                    assert error instanceof FranchiseNotFoundException;
//                    assert error.getMessage().contains("77");
//                })
//                .verify();
//    }
//
//    @Test
//    void shouldFindAllFranchises() {
//        Franchise first = Franchise.builder().id(1L).name("Franchise A").build();
//        Franchise second = Franchise.builder().id(2L).name("Franchise B").build();
//
//        when(franchiseRepository.findAllFranchise()).thenReturn(Flux.just(first, second));
//
//        StepVerifier.create(franchiseUseCase.findAllFranchises())
//                .expectNext(first)
//                .expectNext(second)
//                .verifyComplete();
//    }
//
//    @Test
//    void shouldUpdateFranchiseName() {
//        Franchise existing = Franchise.builder().id(1L).name("Old").build();
//        Franchise updated = Franchise.builder().id(1L).name("New").build();
//
//        when(franchiseRepository.findFrachiseById(1L)).thenReturn(Mono.just(existing));
//        when(franchiseRepository.updateFranchise(any(Franchise.class))).thenReturn(Mono.just(updated));
//
//        StepVerifier.create(franchiseUseCase.updateFranchise(1L, "New"))
//                .expectNext(updated)
//                .verifyComplete();
//
//        verify(franchiseRepository).updateFranchise(argThat(franchise ->
//                franchise.getId().equals(1L) && franchise.getName().equals("New")));
//    }
//
//    @Test
//    void shouldFailUpdatingWhenFranchiseDoesNotExist() {
//        when(franchiseRepository.findFrachiseById(1L)).thenReturn(Mono.empty());
//
//        StepVerifier.create(franchiseUseCase.updateFranchise(1L, "New"))
//                .expectError(FranchiseNotFoundException.class)
//                .verify();
//
//        verify(franchiseRepository, never()).updateFranchise(any(Franchise.class));
//    }
//
//    @Test
//    void shouldDeleteFranchiseById() {
//        Franchise existing = Franchise.builder().id(9L).name("Delete Me").build();
//        when(franchiseRepository.findFrachiseById(9L)).thenReturn(Mono.just(existing));
//        when(franchiseRepository.deleteFranchiseById(9L)).thenReturn(Mono.empty());
//
//        StepVerifier.create(franchiseUseCase.deleteFranchiseById(9L))
//                .expectNext(existing)
//                .verifyComplete();
//
//        verify(franchiseRepository).deleteFranchiseById(9L);
//    }
//
//    @Test
//    void shouldFailDeletingWhenFranchiseDoesNotExist() {
//        when(franchiseRepository.findFrachiseById(9L)).thenReturn(Mono.empty());
//
//        StepVerifier.create(franchiseUseCase.deleteFranchiseById(9L))
//                .expectError(FranchiseNotFoundException.class)
//                .verify();
//
//        verify(franchiseRepository, never()).deleteFranchiseById(any(Long.class));
//    }
//}
//
