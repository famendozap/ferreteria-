package com.ferreteria.inventario.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {
    private Integer id;
    private String codigo;
    private String categoria;
    private String subcategoria;
    private String nombre;
    private String marca;
    private String unidad;
    private Integer precioVenta;
    private Integer stock;
    private String estadoStock; // OK, BAJO, SIN_STOCK
}
