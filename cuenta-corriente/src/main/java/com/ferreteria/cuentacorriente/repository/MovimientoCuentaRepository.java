package com.ferreteria.cuentacorriente.repository;
import com.ferreteria.cuentacorriente.model.MovimientoCuenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface MovimientoCuentaRepository extends JpaRepository<MovimientoCuenta, Integer> {
    List<MovimientoCuenta> findByCuentaIdOrderByFechaDesc(Integer idCuenta);
}
