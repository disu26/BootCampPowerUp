package co.com.pragma.usecase.login;

import co.com.pragma.model.usuario.gateways.UserGateway;
import reactor.core.publisher.Mono;

public class LoginUseCase {

    private final UserGateway userGateway;

    private final JwtService jwtService;

    public LoginUseCase(UserGateway userGateway, JwtService jwtService) {
        this.userGateway = userGateway;
        this.jwtService = jwtService;
    }

    public Mono<String> execute(String email, String password) {
        return userGateway.findByEmail(email)
                .filter(user -> user.getPasswordHash().equals(password))
                .map(jwtService::generateJwtToken)
                .switchIfEmpty(Mono.defer(() -> Mono.error(new Exception("Invalid username or password"))));
    }
}
