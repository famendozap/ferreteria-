package com.ferreteria.pedidos.swagger;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI pedidosOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Pedidos - Ferreteria Los Maestros")
                        .description("Carrito, cotizacion y seguimiento de pedidos (retiro o despacho)")
                        .version("1.0")
                        .contact(new Contact().name("Ferreteria Los Maestros").email("contacto@losmaestros.cl")));
    }
}
