package com.ferreteria.cuentacorriente;
import com.ferreteria.cuentacorriente.dto.ErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
@RestControllerAdvice
public class ManejadorErrores {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> manejarErroresValidacion(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errores = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(e -> errores.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.badRequest().body(new ErrorDTO(LocalDateTime.now(), 400, "Error de validacion", errores, request.getRequestURI()));
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDTO> manejarErroresDB(DataIntegrityViolationException ex, HttpServletRequest request) {
        Map<String, String> errores = new HashMap<>();
        errores.put("base_de_datos", "Ya existe una cuenta corriente para ese cliente");
        return ResponseEntity.status(409).body(new ErrorDTO(LocalDateTime.now(), 409, "Conflicto de datos", errores, request.getRequestURI()));
    }
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> manejarErrorGeneral(Exception ex, HttpServletRequest request) {
        Map<String, String> errores = new HashMap<>();
        errores.put("error", ex.getMessage());
        return ResponseEntity.status(500).body(new ErrorDTO(LocalDateTime.now(), 500, "Error interno del servidor", errores, request.getRequestURI()));
    }
}
