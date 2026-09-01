package com.ferreteria.autenticacion;
import com.ferreteria.autenticacion.model.Roles;
import com.ferreteria.autenticacion.model.Usuario;
import com.ferreteria.autenticacion.repository.RolesRepository;
import com.ferreteria.autenticacion.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Carga datos de prueba al levantar el servicio (solo si la tabla de
 * roles esta vacia), para poder probar el login sin tener que crear
 * usuarios a mano la primera vez.
 */
@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(RolesRepository rolesRepo, UsuarioRepository usuarioRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            if (rolesRepo.count() == 0) {
                Roles admin = rolesRepo.save(new Roles(null, "ADMINISTRADOR"));
                Roles vendedor = rolesRepo.save(new Roles(null, "VENDEDOR"));
                Roles contratista = rolesRepo.save(new Roles(null, "CONTRATISTA"));

                usuarioRepo.save(new Usuario(null, "Manuel", "Rojas", "manuel.rojas@losmaestros.cl",
                        "+56911111111", passwordEncoder.encode("admin123"), admin, true));
                usuarioRepo.save(new Usuario(null, "Carla", "Munoz", "carla.munoz@losmaestros.cl",
                        "+56922222222", passwordEncoder.encode("vendedor123"), vendedor, true));
                usuarioRepo.save(new Usuario(null, "Francisco", "Soto", "contacto@andina-cl.com",
                        "+56933333333", passwordEncoder.encode("contratista123"), contratista, true));
            }
        };
    }
}
