package com.ferreteria.cuentacorriente.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MovimientoRequestDTO {
    @NotBlank @Email
    private String mailCliente;
    @NotNull @Positive
    private Integer monto;
    private Integer idPedido;
    private String descripcion;
}
