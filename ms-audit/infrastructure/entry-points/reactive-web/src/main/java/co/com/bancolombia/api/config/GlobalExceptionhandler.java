package co.com.bancolombia.api.config;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionhandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionhandler.class);

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(Exception e, ServerWebExchange exchange) {
        log.error("Unhandled exception on path {}: ", exchange.getRequest().getPath().value(), e);
        return buildErrorResponse("Internal server error", HttpStatus.INTERNAL_SERVER_ERROR, exchange);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalArg(IllegalArgumentException e, ServerWebExchange exchange) {
        log.error("Illegal argument on path {}: ", exchange.getRequest().getPath().value(), e);
        return buildErrorResponse(e.getMessage(), HttpStatus.BAD_REQUEST, exchange);
    }

    private ResponseEntity<Map<String, Object>> buildErrorResponse(String message, HttpStatus status, ServerWebExchange exchange) {
        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put("timestamp", LocalDateTime.now());
        errorBody.put("status", status.value());
        errorBody.put("error", status.getReasonPhrase());
        errorBody.put("message", message);
        errorBody.put("path", exchange.getRequest().getPath().value());
        return ResponseEntity.status(status).body(errorBody);
    }
}

