package co.com.bancolombia.api;

import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.RouterOperation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {
    @Bean
    @RouterOperation(
            path = "/api/audit/events",
            method = RequestMethod.GET,
            beanClass = Handler.class,
            beanMethod = "getAuditHistory",
            operation = @Operation(
                    operationId = "getAuditHistory",
                    summary = "Get audit history",
                    description = "Get audit history"
            )
    )
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(GET("/api/audit/events"), handler::getAuditHistory);
    }
}
