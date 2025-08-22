package co.com.pragma.r2dbc;

import co.com.pragma.model.usuario.User;
import co.com.pragma.model.usuario.gateways.UserGateway;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public class UserRepositoryAdapter
        implements UserGateway {

    private final UserRepository repository;

    public UserRepositoryAdapter(UserRepository repository) {
        this.repository = repository;
    }

    @Override
    public Mono<User> findByEmail(String email) {
        return repository.findByEmail(email);
    }

    @Override
    public Mono<User> save(User user) {
        return repository.save(user);
    }
}
