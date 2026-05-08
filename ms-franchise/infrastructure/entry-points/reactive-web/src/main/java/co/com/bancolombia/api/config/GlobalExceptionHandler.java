package co.com.bancolombia.api.config;

import co.com.bancolombia.model.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(FranchiseNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleFranchiseNotFound(FranchiseNotFoundException ex, ServerWebExchange exchange) {
        log.error("Franchise not found on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, exchange);
    }

    @ExceptionHandler(BranchNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleBranchNotFound(BranchNotFoundException ex, ServerWebExchange exchange) {
        log.error("Branch not found on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, exchange);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleProductNotFound(ProductNotFoundException ex,  ServerWebExchange exchange) {
        log.error("Product not found on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND, exchange);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Map<String, Object>> handleBusinessConflict(BusinessException ex, ServerWebExchange exchange) {
        log.error("Business exception on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.CONFLICT, exchange);
    }

    @ExceptionHandler(SecurityException.class)
    public ResponseEntity<Map<String, Object>> handleSecurity(SecurityException ex, ServerWebExchange exchange) {
        log.error("Security exception on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.FORBIDDEN, exchange);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArgument(IllegalArgumentException ex, ServerWebExchange exchange) {
        log.error("Argument exception on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.BAD_REQUEST, exchange);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalState(IllegalStateException ex, ServerWebExchange exchange) {
        log.error("Illegal state on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.CONFLICT,  exchange);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception ex, ServerWebExchange exchange) {
        log.error("Unhandled exception on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR, exchange);
    }

    @ExceptionHandler(DatabaseConnectionException.class)
    public ResponseEntity<Map<String, Object>> handleDatabaseConnectionException(DatabaseConnectionException ex, ServerWebExchange exchange) {
        log.error("Database connection error on path {}: ", exchange.getRequest().getPath().value(), ex);
        return buildErrorResponse(ex.getMessage(), HttpStatus.SERVICE_UNAVAILABLE, exchange);
    }

    private ResponseEntity<Map<String, Object>> buildErrorResponse(String message, HttpStatus status, ServerWebExchange exchange) {

        Map<String, Object> error = new HashMap<>();
        error.put("timestamp", LocalDateTime.now());
        error.put("status", status.value());
        error.put("error", status.getReasonPhrase());
        error.put("message", message);
        error.put("path", exchange.getRequest().getPath().value());


        return ResponseEntity.status(status).body(error);
    }
}
