package com.ferreteria.cuentacorriente;
import com.ferreteria.cuentacorriente.model.CuentaCorriente;
import com.ferreteria.cuentacorriente.repository.CuentaCorrienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Cuenta corriente de prueba para el contratista demo (ver autenticacion.DataLoader). */
@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(CuentaCorrienteRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new CuentaCorriente(null, "contacto@andina-cl.com", 184500, 1000000, true));
            }
        };
    }
}
