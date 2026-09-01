package com.ferreteria.pedidos.dto;
import com.ferreteria.pedidos.model.FormaPago;
import com.ferreteria.pedidos.model.TipoEntrega;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/** Lo que envia el frontend (React) al confirmar el carrito. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequestDTO {
    @NotBlank @Email
    private String mailCliente;
    @NotNull
    private TipoEntrega tipoEntrega;
    private String direccionDespacho;
    private String comuna;
    @NotNull
    private FormaPago formaPago;
    @NotEmpty(message = "El pedido debe tener al menos un producto")
    @Valid
    private List<DetallePedidoDTO> detalle;
}
