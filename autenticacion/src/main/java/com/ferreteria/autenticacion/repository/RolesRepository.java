package com.ferreteria.autenticacion.repository;
import com.ferreteria.autenticacion.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface RolesRepository extends JpaRepository<Roles, Integer> {
    Optional<Roles> findByTipoDeRol(String tipoDeRol);
}
