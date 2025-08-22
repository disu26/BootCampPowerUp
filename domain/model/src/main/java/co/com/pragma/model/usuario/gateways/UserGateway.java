package co.com.pragma.model.usuario.gateways;

import co.com.pragma.model.usuario.User;
import reactor.core.publisher.Mono;

public interface UserGateway {

    Mono<User> findByEmail(String email);

    Mono<User> save(User user);
}
