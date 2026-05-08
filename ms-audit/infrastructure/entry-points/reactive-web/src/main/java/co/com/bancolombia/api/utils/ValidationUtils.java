package co.com.bancolombia.api.utils;

import co.com.bancolombia.model.auditevent.AuditEvent;
import reactor.core.publisher.Mono;

import java.time.Instant;

public class ValidationUtils {

    private ValidationUtils() {}

    public static Mono<String> validateFranchiseId(String franchiseId) {
        try {
            Long.parseLong(franchiseId);
            return Mono.just(franchiseId);
        } catch (NumberFormatException e) {
            return Mono.error(new IllegalArgumentException(ErrorMessages.FRANCHISE_ID_INVALID));
        }
    }

    public static Mono<String> validateBranchId(String branchId) {
        try {
            Long.parseLong(branchId);
            return Mono.just(branchId);
        } catch (NumberFormatException e) {
            return Mono.error(new IllegalArgumentException(ErrorMessages.BRANCH_ID_INVALID));
        }
    }

}
