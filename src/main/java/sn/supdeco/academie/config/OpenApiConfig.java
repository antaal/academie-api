package sn.supdeco.academie.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI academieOpenApi() {
        return new OpenAPI().info(new Info()
                .title("Academie API")
                .version("1.0")
                .description("API de gestion académique de Supdeco"));
    }
}