package com.ferreteria.cuentacorriente.swagger;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI cuentaCorrienteOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Cuenta Corriente - Ferreteria Los Maestros")
                        .description("Saldo y movimientos de cuenta corriente de contratistas")
                        .version("1.0")
                        .contact(new Contact().name("Ferreteria Los Maestros").email("contacto@losmaestros.cl")));
    }
}
