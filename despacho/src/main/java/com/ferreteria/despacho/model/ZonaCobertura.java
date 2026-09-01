package com.ferreteria.despacho.model;
import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "zona_cobertura")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ZonaCobertura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "La comuna no puede estar vacia")
    @Column(nullable = false, unique = true, length = 80)
    @Schema(example = "La Serena")
    private String comuna;

    @NotNull
    @PositiveOrZero
    @Column(name = "distancia_max_km", nullable = false)
    @Schema(example = "15")
    private Integer distanciaMaxKm;

    @NotNull
    @PositiveOrZero
    @Column(name = "costo_despacho", nullable = false)
    @Schema(example = "4990")
    private Integer costoDespacho;

    @Column(nullable = false)
    @Schema(example = "true")
    private Boolean activa = true;
}
