package co.com.pragma.api;

import co.com.pragma.model.usuario.User;
import co.com.pragma.usecase.register.RegisterUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthenticationHandler {

    private final RegisterUseCase registerUseCase;

    public Mono<ServerResponse> register(ServerRequest request) {
        return request.bodyToMono(User.class)
                        .flatMap(registerUseCase::save)
                        .flatMap(user -> ServerResponse.ok().bodyValue(user))
                        .switchIfEmpty(ServerResponse.badRequest().build());
    }
}
