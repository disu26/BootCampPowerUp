package co.com.pragma.usecase.login;

import co.com.pragma.model.usuario.User;

public interface JwtService {
    String generateJwtToken(User user);

    Boolean validateJwtToken(String token);

    String extractEmailFromJwt(String token);
}
