package co.com.pragma.api;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
@RequiredArgsConstructor
public class AuthenticationRouter {

    @Bean
    public RouterFunction<ServerResponse> routerFunction(AuthenticationHandler authenticationHandler) {
        return route().POST("/usuarios", authenticationHandler::register)
                .build();
    }
}
