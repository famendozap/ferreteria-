package com.ferreteria.pedidos.controller;
import com.ferreteria.pedidos.dto.PedidoRequestDTO;
import com.ferreteria.pedidos.model.EstadoPedido;
import com.ferreteria.pedidos.model.Pedido;
import com.ferreteria.pedidos.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@Tag(name = "Pedidos", description = "Carrito, cotizacion y seguimiento de pedidos")
@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService service;

    @Operation(summary = "Crear pedido", description = "Recibe el carrito confirmado por el cliente (retiro o despacho), calcula totales, descuenta stock en Inventario y consulta el costo de despacho en el microservicio Despacho.")
    @PostMapping("/crear")
    public ResponseEntity<Pedido> crear(@Valid @RequestBody PedidoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @Operation(summary = "Listar mis pedidos", description = "Historial de pedidos de un cliente (contratista o particular), ordenado del mas reciente al mas antiguo.")
    @GetMapping("/cliente/{mail}")
    public ResponseEntity<?> listarPorCliente(@PathVariable String mail) {
        return ResponseEntity.ok(service.listarPorCliente(mail));
    }

    @Operation(summary = "Listar todos los pedidos", description = "Para el panel de administracion/vendedor.")
    @GetMapping("/listar")
    public ResponseEntity<?> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @Operation(summary = "Listar pedidos por estado")
    @GetMapping("/estado/{estado}")
    public ResponseEntity<?> listarPorEstado(@PathVariable EstadoPedido estado) {
        return ResponseEntity.ok(service.listarPorEstado(estado));
    }

    @Operation(summary = "Buscar pedido por ID")
    @GetMapping("/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Pedido no encontrado"));
    }

    @Operation(summary = "Actualizar estado del pedido", description = "Usado por el vendedor/administrador para mover el pedido entre PENDIENTE, CONFIRMADO, EN_PREPARACION, DESPACHADO, ENTREGADO o CANCELADO.")
    @PatchMapping("/estado/{id}/{estado}")
    public ResponseEntity<?> actualizarEstado(@PathVariable Integer id, @PathVariable EstadoPedido estado) {
        return service.actualizarEstado(id, estado).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Pedido no encontrado"));
    }
}
