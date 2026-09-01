package com.ferreteria.cuentacorriente.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cuenta_corriente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CuentaCorriente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank @Email
    @Column(name = "mail_cliente", nullable = false, unique = true)
    @Schema(example = "contacto@andina-cl.com")
    private String mailCliente;

    @NotNull
    @Column(name = "saldo_pendiente", nullable = false)
    @Schema(example = "184500")
    private Integer saldoPendiente = 0;

    @NotNull
    @Column(name = "cupo_maximo", nullable = false)
    @Schema(example = "1000000")
    private Integer cupoMaximo = 500000;

    @Column(nullable = false)
    private Boolean activa = true;
}
