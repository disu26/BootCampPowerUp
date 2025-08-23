package co.com.pragma.config;

import co.com.pragma.model.user.gateways.UserGateway;
import co.com.pragma.usecase.register.RegisterUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "co.com.pragma.usecase",
        includeFilters = {
                @ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")
        },
        useDefaultFilters = false)
public class UseCasesConfig {

    @Bean
    RegisterUseCase registerUseCase(UserGateway userGateway) {
        return new RegisterUseCase(userGateway);
    }
}
