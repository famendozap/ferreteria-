package com.ferreteria.cuentacorriente.controller;
import com.ferreteria.cuentacorriente.dto.MovimientoRequestDTO;
import com.ferreteria.cuentacorriente.model.CuentaCorriente;
import com.ferreteria.cuentacorriente.service.CuentaCorrienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@Tag(name = "Cuenta Corriente", description = "Saldo y movimientos de cuenta corriente de contratistas")
@RestController
@RequestMapping("/cuenta-corriente")
public class CuentaCorrienteController {
    @Autowired
    private CuentaCorrienteService service;

    @Operation(summary = "Consultar saldo por cliente")
    @GetMapping("/saldo/{mail}")
    public ResponseEntity<?> consultarSaldo(@PathVariable String mail) {
        return service.consultarSaldo(mail).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("El cliente no tiene cuenta corriente"));
    }

    @Operation(summary = "Historial de movimientos de una cuenta")
    @GetMapping("/movimientos/{idCuenta}")
    public ResponseEntity<?> historial(@PathVariable Integer idCuenta) {
        return ResponseEntity.ok(service.historial(idCuenta));
    }

    @Operation(summary = "Abrir cuenta corriente", description = "Requiere rol ADMINISTRADOR. Se usa al aprobar a un contratista.")
    @PostMapping("/abrir")
    public ResponseEntity<?> abrirCuenta(@Valid @RequestBody CuentaCorriente cuenta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.abrirCuenta(cuenta));
    }

    @Operation(summary = "Registrar cargo", description = "Usado por el microservicio de Pedidos cuando la forma de pago es CUENTA_CORRIENTE.")
    @PostMapping("/cargo")
    public ResponseEntity<?> registrarCargo(@Valid @RequestBody MovimientoRequestDTO request) {
        return service.registrarCargo(request).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("El cliente no tiene cuenta corriente"));
    }

    @Operation(summary = "Registrar pago", description = "El contratista abona a su cuenta corriente.")
    @PostMapping("/pago")
    public ResponseEntity<?> registrarPago(@Valid @RequestBody MovimientoRequestDTO request) {
        return service.registrarPago(request).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("El cliente no tiene cuenta corriente"));
    }
}
