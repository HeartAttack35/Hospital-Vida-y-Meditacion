package com.hospital_vm.cl.hospital_vm.dto;

import lombok.Data;
import java.util.Date;

@Data
public class AtencionDetalleDTO {
    private Integer idAtencion;
    private Date fechaAtencion;
    private String comentario;
    private Double costo;
    private MedicoDTO medico;
}
