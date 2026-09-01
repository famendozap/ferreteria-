package com.ferreteria.pedidos.config;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * RestTemplate balanceado por Eureka: permite llamar a otro
 * microservicio usando su nombre logico (ej. "http://INVENTARIO/...")
 * en vez de una URL fija. Se usa para descontar stock en Inventario
 * y para consultar cobertura en Despacho al confirmar un pedido.
 *
 * Se usa HttpComponentsClientHttpRequestFactory (Apache HttpClient) en
 * vez del factory por defecto de RestTemplate, porque el cliente HTTP
 * base del JDK no soporta el metodo PATCH que usa descontar-stock.
 */
@Configuration
public class RestTemplateConfig {
    @Bean
    @LoadBalanced
    public RestTemplate restTemplate() {
        return new RestTemplate(new HttpComponentsClientHttpRequestFactory());
    }
}
