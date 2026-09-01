package com.ferreteria.autenticacion.controller;
import com.ferreteria.autenticacion.model.Usuario;
import com.ferreteria.autenticacion.service.UsuarioService;
import com.ferreteria.autenticacion.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@Tag(name = "Usuarios", description = "Gestion de usuarios del sistema (panel de administracion)")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
    @Autowired
    private UsuarioService service;
    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Listar usuarios", description = "Requiere header Authorization con token JWT valido.")
    @GetMapping("/listar")
    public ResponseEntity<?> listar(@RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!tokenValido(authHeader)) return ResponseEntity.status(401).body("Token requerido. Inicia sesion primero.");
        return ResponseEntity.ok(service.listar());
    }

    @Operation(summary = "Buscar usuario por ID")
    @GetMapping("/id/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Usuario no encontrado"));
    }

    @Operation(summary = "Buscar usuario por correo")
    @GetMapping("/mail/{mail}")
    public ResponseEntity<?> buscarPorMail(@PathVariable String mail,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!tokenValido(authHeader)) return ResponseEntity.status(401).body("Token requerido.");
        return service.buscarPorMail(mail).<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Usuario no encontrado"));
    }

    @Operation(summary = "Buscar usuarios por rol")
    @GetMapping("/rol/{idRoles}")
    public ResponseEntity<?> buscarPorRol(@PathVariable Integer idRoles,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!tokenValido(authHeader)) return ResponseEntity.status(401).body("Token requerido.");
        return ResponseEntity.ok(service.buscarPorRol(idRoles));
    }

    @Operation(summary = "Registrar usuario", description = "Solo ADMINISTRADOR puede crear usuarios internos; el registro publico de contratistas usa este mismo endpoint sin restriccion de rol si se define asi en el Gateway.")
    @PostMapping("/agregar")
    public ResponseEntity<String> agregar(@Valid @RequestBody Usuario usuario,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        service.guardar(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario agregado correctamente");
    }

    @Operation(summary = "Actualizar usuario", description = "Requiere header Authorization con rol ADMINISTRADOR.")
    @PutMapping("/actualizar/{id}")
    public ResponseEntity<String> actualizar(@PathVariable Integer id, @Valid @RequestBody Usuario usuario,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!tokenValido(authHeader)) return ResponseEntity.status(401).body("Token requerido.");
        if (!esAdministrador(authHeader)) return ResponseEntity.status(403).body("Acceso denegado. Solo ADMINISTRADOR puede actualizar usuarios.");
        return service.actualizar(id, usuario).map(u -> ResponseEntity.ok("Usuario actualizado correctamente"))
                .orElse(ResponseEntity.status(404).body("Usuario no encontrado"));
    }

    @Operation(summary = "Eliminar usuario", description = "Requiere header Authorization con rol ADMINISTRADOR.")
    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id,
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        if (!tokenValido(authHeader)) return ResponseEntity.status(401).body("Token requerido.");
        if (!esAdministrador(authHeader)) return ResponseEntity.status(403).body("Acceso denegado. Solo ADMINISTRADOR puede eliminar usuarios.");
        if (service.eliminar(id)) return ResponseEntity.ok("Usuario eliminado correctamente");
        return ResponseEntity.status(404).body("Usuario no encontrado");
    }

    private boolean tokenValido(String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) return false;
        return jwtUtil.validarToken(authHeader.substring(7));
    }
    private boolean esAdministrador(String authHeader) {
        return "ADMINISTRADOR".equalsIgnoreCase(jwtUtil.extraerRol(authHeader.substring(7)));
    }
}
