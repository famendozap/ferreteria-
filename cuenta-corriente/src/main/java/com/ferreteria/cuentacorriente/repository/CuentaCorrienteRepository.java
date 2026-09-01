package com.ferreteria.cuentacorriente.repository;
import com.ferreteria.cuentacorriente.model.CuentaCorriente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
@Repository
public interface CuentaCorrienteRepository extends JpaRepository<CuentaCorriente, Integer> {
    Optional<CuentaCorriente> findByMailCliente(String mailCliente);
}
