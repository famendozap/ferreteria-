package com.ferreteria.autenticacion.model;
import jakarta.persistence.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Usuario del sistema. Los tres roles posibles (ver DataLoader):
 * ADMINISTRADOR (dueño/dueña de la ferreteria), VENDEDOR (empleado de
 * mesón) y CONTRATISTA (cliente frecuente con cuenta corriente).
 */
@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(max = 100, message = "nombre no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    @Schema(example = "Manuel")
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacio")
    @Size(max = 100, message = "apellido no puede superar los 100 caracteres")
    @Column(nullable = false, length = 100)
    @Schema(example = "Rojas")
    private String apellido;

    @NotBlank(message = "El mail no puede estar vacio")
    @Email(message = "El mail debe tener un formato valido")
    @Column(nullable = false, unique = true)
    @Schema(example = "manuel.rojas@losmaestros.cl")
    private String mail;

    @Size(max = 20, message = "telefono no puede superar los 20 caracteres")
    @Column(length = 20)
    @Schema(example = "+56912345678")
    private String telefono;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "La contrasena no puede estar vacia")
    @Column(nullable = false)
    @Schema(example = "MiClaveSegura123")
    private String pass;

    @ManyToOne
    @JoinColumn(name = "id_roles", nullable = false)
    private Roles roles;

    @Column(nullable = false)
    @Schema(example = "true")
    private Boolean activo = true;
}
