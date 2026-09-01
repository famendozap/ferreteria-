package com.ferreteria.cuentacorriente.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.Map;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorDTO {
    private LocalDateTime fecha;
    private int codigo;
    private String mensaje;
    private Map<String, String> detalles;
    private String ruta;
}
