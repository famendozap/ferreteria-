package com.ferreteria.despacho;
import com.ferreteria.despacho.model.ZonaCobertura;
import com.ferreteria.despacho.repository.ZonaCoberturaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Comunas cubiertas alrededor de La Serena (Region de Coquimbo). */
@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(ZonaCoberturaRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new ZonaCobertura(null, "La Serena", 12, 3990, true));
                repo.save(new ZonaCobertura(null, "Coquimbo", 18, 4990, true));
                repo.save(new ZonaCobertura(null, "Vicuna", 45, 8990, true));
                repo.save(new ZonaCobertura(null, "Ovalle", 85, 12990, true));
                repo.save(new ZonaCobertura(null, "Andacollo", 55, 9990, true));
            }
        };
    }
}
