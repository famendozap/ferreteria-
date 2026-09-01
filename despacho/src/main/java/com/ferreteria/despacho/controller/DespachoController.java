package com.ferreteria.despacho.controller;
import com.ferreteria.despacho.model.ZonaCobertura;
import com.ferreteria.despacho.service.DespachoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@Tag(name = "Despacho", description = "Zonas de cobertura y costo de despacho a obra/domicilio")
@RestController
@RequestMapping("/despacho")
public class DespachoController {
    @Autowired
    private DespachoService service;

    @Operation(summary = "Listar zonas de cobertura activas")
    @GetMapping("/zonas")
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Verificar cobertura por comuna", description = "Usado por el frontend al calcular el costo de despacho en el carrito.")
    @GetMapping("/verificar/{comuna}")
    public ResponseEntity<?> verificar(@PathVariable String comuna) {
        return ResponseEntity.ok(service.verificarCobertura(comuna));
    }

    @Operation(summary = "Agregar zona de cobertura")
    @PostMapping("/agregar")
    public ResponseEntity<String> agregar(@Valid @RequestBody ZonaCobertura zona) {
        service.guardar(zona);
        return ResponseEntity.status(HttpStatus.CREATED).body("Zona de cobertura agregada correctamente");
    }

    @Operation(summary = "Eliminar zona de cobertura")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        if (service.eliminar(id)) return ResponseEntity.ok("Zona eliminada correctamente");
        return ResponseEntity.status(404).body("Zona no encontrada");
    }
}
