package com.ferreteria.autenticacion.controller;
import com.ferreteria.autenticacion.dto.LoginRequestDTO;
import com.ferreteria.autenticacion.dto.LoginResponseDTO;
import com.ferreteria.autenticacion.model.Usuario;
import com.ferreteria.autenticacion.repository.UsuarioRepository;
import com.ferreteria.autenticacion.util.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@CrossOrigin(origins = "*")
@Tag(name = "Autenticacion", description = "Login y validacion de tokens JWT")
@RestController
@RequestMapping("/auth")
public class LoginController {
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    @Operation(summary = "Iniciar sesion", description = "Valida mail y contrasena, retorna un token JWT y el rol del usuario.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login exitoso"),
            @ApiResponse(responseCode = "401", description = "Credenciales invalidas"),
            @ApiResponse(responseCode = "403", description = "Usuario desactivado")
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO request) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findByMail(request.getMail());
        if (usuarioOpt.isEmpty()) return ResponseEntity.status(401).body("Usuario no encontrado");
        Usuario usuario = usuarioOpt.get();
        if (!Boolean.TRUE.equals(usuario.getActivo())) return ResponseEntity.status(403).body("Usuario desactivado, contacta al administrador");
        if (!passwordEncoder.matches(request.getPass(), usuario.getPass())) return ResponseEntity.status(401).body("Contrasena incorrecta");
        String token = jwtUtil.generarToken(usuario.getMail(), usuario.getRoles().getTipoDeRol());
        return ResponseEntity.ok(new LoginResponseDTO("Login exitoso", usuario.getMail(), usuario.getRoles().getTipoDeRol(), token));
    }

    @Operation(summary = "Validar token JWT", description = "Verifica si un token es valido y no ha expirado.")
    @PostMapping("/validar")
    public ResponseEntity<?> validarToken(@RequestParam String token) {
        if (jwtUtil.validarToken(token)) {
            return ResponseEntity.ok("Token valido para: " + jwtUtil.extraerMail(token) + " | Rol: " + jwtUtil.extraerRol(token));
        }
        return ResponseEntity.status(401).body("Token invalido o expirado");
    }
}
