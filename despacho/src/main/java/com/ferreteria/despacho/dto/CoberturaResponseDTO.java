package com.ferreteria.despacho.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CoberturaResponseDTO {
    private boolean cubierta;
    private String comuna;
    private Integer costoDespacho;
    private String mensaje;
}
