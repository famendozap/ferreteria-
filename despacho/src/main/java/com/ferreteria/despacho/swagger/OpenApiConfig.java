package com.ferreteria.despacho.swagger;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI despachoOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Despacho - Ferreteria Los Maestros")
                        .description("Zonas de cobertura para despacho a domicilio/obra")
                        .version("1.0")
                        .contact(new Contact().name("Ferreteria Los Maestros").email("contacto@losmaestros.cl")));
    }
}
