package com.ferreteria.inventario.model;
import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "producto")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El codigo no puede estar vacio")
    @Column(nullable = false, unique = true, length = 20)
    @Schema(example = "MC001")
    private String codigo;

    @NotBlank(message = "La categoria no puede estar vacia")
    @Column(nullable = false, length = 60)
    @Schema(example = "Mat. Construccion")
    private String categoria;

    @Column(length = 60)
    @Schema(example = "Cementos")
    private String subcategoria;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Column(nullable = false, length = 150)
    @Schema(example = "Cemento Polpaico gris 25 kg")
    private String nombre;

    @Column(length = 60)
    @Schema(example = "Polpaico")
    private String marca;

    @Column(length = 20)
    @Schema(example = "Saco")
    private String unidad;

    @NotNull(message = "El precio de compra no puede ser nulo")
    @PositiveOrZero
    @Column(name = "precio_compra", nullable = false)
    @Schema(example = "3200")
    private Integer precioCompra;

    @NotNull(message = "El precio de venta no puede ser nulo")
    @PositiveOrZero
    @Column(name = "precio_venta", nullable = false)
    @Schema(example = "5990")
    private Integer precioVenta;

    @NotNull(message = "El stock no puede ser nulo")
    @PositiveOrZero
    @Column(nullable = false)
    @Schema(example = "80")
    private Integer stock;

    @NotNull(message = "El stock minimo no puede ser nulo")
    @PositiveOrZero
    @Column(name = "stock_minimo", nullable = false)
    @Schema(example = "20")
    private Integer stockMinimo;
}
