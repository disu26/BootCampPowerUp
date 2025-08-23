package co.com.pragma.config;

import co.com.pragma.model.user.User;
import co.com.pragma.model.user.gateways.UserGateway;
import org.reactivecommons.utils.ObjectMapper;
import org.reactivecommons.utils.ObjectMapperImp;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

@Configuration
public class ObjectMapperConfig {

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapperImp();
    }

    @Bean
    public UserGateway userGateway() {
        return userResumeGateway;
    }

    private final UserGateway userResumeGateway = new UserGateway() {
        @Override
        public Mono<User> findByEmail(String email) {
            return Mono.just(User.builder().build());
        }

        @Override
        public Mono<User> save(User user) {
            return Mono.just(User.builder().build());
        }
    };
}
