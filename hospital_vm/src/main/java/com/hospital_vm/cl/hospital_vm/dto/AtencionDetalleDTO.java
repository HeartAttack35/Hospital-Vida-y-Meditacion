package com.hospital_vm.cl.hospital_vm.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AtencionDetalleDTO {
    private Integer idAtencion;
    private LocalDate fechaAtencion;
    private String comentario;
    private Double costo;
    private MedicoDTO medico;
}
