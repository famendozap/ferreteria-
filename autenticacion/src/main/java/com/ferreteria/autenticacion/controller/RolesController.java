package com.ferreteria.autenticacion.controller;
import com.ferreteria.autenticacion.model.Roles;
import com.ferreteria.autenticacion.service.RolesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@Tag(name = "Roles", description = "Roles disponibles en el sistema: ADMINISTRADOR, VENDEDOR, CONTRATISTA")
@RestController
@RequestMapping("/roles")
public class RolesController {
    @Autowired
    private RolesService service;

    @Operation(summary = "Listar roles")
    @GetMapping("/listar")
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Crear rol")
    @PostMapping("/agregar")
    public ResponseEntity<?> agregar(@RequestBody Roles roles) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(roles));
    }
}
