package br.com.portfolio.transaction_service.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI api() {

        return new OpenAPI()

                .info(new Info().title("Bank Transaction API")
                                .description("""
                                        API responsável pelo processamento
                                        de transações bancárias utilizando
                                        arquitetura baseada em eventos.
                                        """)
                                .version("1.0")
                                .contact(new Contact().name("Matheus Phelipe")
                                                .email("seu-email@email.com")
                                )
                                .license(new License().name("MIT"))
                )

                .externalDocs(new ExternalDocumentation().description("GitHub")
                        .url("https://github.com/seuusuario/bank-transaction")
                );
    }
}