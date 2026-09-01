package com.ferreteria.apigateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Filtro global (se aplica a todas las rutas). Deja registro en el log de
 * cada peticion que entra al Gateway y de la respuesta que sale, con el
 * tiempo que demoro el microservicio destino. Sirve para depurar
 * problemas de interoperabilidad entre servicios desde un solo lugar.
 */
@Component
public class LoggingGlobalFilter implements GlobalFilter, Ordered {

    private static final Logger log = LoggerFactory.getLogger(LoggingGlobalFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        long inicio = System.currentTimeMillis();

        log.info(">>> Entrando al Gateway: {} {}", request.getMethod(), request.getURI());

        return chain.filter(exchange).then(Mono.fromRunnable(() -> {
            long duracionMs = System.currentTimeMillis() - inicio;
            log.info("<<< Respuesta del Gateway: {} {} -> {} ({} ms)",
                    request.getMethod(),
                    request.getURI(),
                    exchange.getResponse().getStatusCode(),
                    duracionMs);
        }));
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
