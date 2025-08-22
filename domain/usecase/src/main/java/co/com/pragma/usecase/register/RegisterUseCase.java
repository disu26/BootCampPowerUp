package co.com.pragma.usecase.register;

import co.com.pragma.model.usuario.User;
import co.com.pragma.model.usuario.gateways.UserGateway;
import reactor.core.publisher.Mono;

public record RegisterUseCase(UserGateway userGateway) {

    public Mono<User> save(User user) {
        return userGateway.save(user);
    }
}
