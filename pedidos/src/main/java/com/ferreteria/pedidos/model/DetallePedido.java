package com.ferreteria.pedidos.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "detalle_pedido")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_pedido", nullable = false)
    @JsonIgnore
    private Pedido pedido;

    @NotBlank
    @Column(name = "codigo_producto", nullable = false, length = 20)
    private String codigoProducto;

    @NotBlank
    @Column(name = "nombre_producto", nullable = false, length = 150)
    private String nombreProducto;

    @NotNull
    @Positive
    @Column(name = "precio_unitario", nullable = false)
    private Integer precioUnitario;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer cantidad;

    @NotNull
    @Column(nullable = false)
    private Integer subtotal;
}
