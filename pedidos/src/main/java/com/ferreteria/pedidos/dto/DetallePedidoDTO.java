package com.ferreteria.pedidos.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedidoDTO {
    @NotBlank
    private String codigoProducto;
    @NotBlank
    private String nombreProducto;
    @NotNull @Positive
    private Integer precioUnitario;
    @NotNull @Positive
    private Integer cantidad;
}
