package co.com.pragma.usecase.register;

import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserGateway;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class RegisterUseCase {

    private final UserGateway userGateway;

    public Mono<User> save(User user) {
        return userGateway.save(user);
    }
}
