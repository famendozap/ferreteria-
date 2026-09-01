package com.ferreteria.cuentacorriente.service;
import com.ferreteria.cuentacorriente.dto.MovimientoRequestDTO;
import com.ferreteria.cuentacorriente.model.CuentaCorriente;
import com.ferreteria.cuentacorriente.model.MovimientoCuenta;
import com.ferreteria.cuentacorriente.model.TipoMovimiento;
import com.ferreteria.cuentacorriente.repository.CuentaCorrienteRepository;
import com.ferreteria.cuentacorriente.repository.MovimientoCuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CuentaCorrienteService {
    @Autowired
    private CuentaCorrienteRepository cuentaRepo;
    @Autowired
    private MovimientoCuentaRepository movimientoRepo;

    public Optional<CuentaCorriente> consultarSaldo(String mailCliente) {
        return cuentaRepo.findByMailCliente(mailCliente);
    }

    public List<MovimientoCuenta> historial(Integer idCuenta) {
        return movimientoRepo.findByCuentaIdOrderByFechaDesc(idCuenta);
    }

    public CuentaCorriente abrirCuenta(CuentaCorriente cuenta) {
        return cuentaRepo.save(cuenta);
    }

    /** Cargo a la cuenta corriente, por ejemplo al confirmar un pedido con forma de pago CUENTA_CORRIENTE. */
    public Optional<MovimientoCuenta> registrarCargo(MovimientoRequestDTO req) {
        return cuentaRepo.findByMailCliente(req.getMailCliente()).map(cuenta -> {
            cuenta.setSaldoPendiente(cuenta.getSaldoPendiente() + req.getMonto());
            cuentaRepo.save(cuenta);
            MovimientoCuenta mov = new MovimientoCuenta(null, cuenta, req.getIdPedido(), req.getMonto(),
                    TipoMovimiento.CARGO, req.getDescripcion(), java.time.LocalDateTime.now());
            return movimientoRepo.save(mov);
        });
    }

    /** Pago que hace el contratista para disminuir su deuda (ej. pago mensual). */
    public Optional<MovimientoCuenta> registrarPago(MovimientoRequestDTO req) {
        return cuentaRepo.findByMailCliente(req.getMailCliente()).map(cuenta -> {
            int nuevoSaldo = Math.max(0, cuenta.getSaldoPendiente() - req.getMonto());
            cuenta.setSaldoPendiente(nuevoSaldo);
            cuentaRepo.save(cuenta);
            MovimientoCuenta mov = new MovimientoCuenta(null, cuenta, req.getIdPedido(), req.getMonto(),
                    TipoMovimiento.PAGO, req.getDescripcion(), java.time.LocalDateTime.now());
            return movimientoRepo.save(mov);
        });
    }
}
