package com.hospital_vm.cl.hospital_vm.dto;

import lombok.Data;

@Data
public class MedicoDTO {
    private Integer id;
    private String nombreCompleto;
    private String apellido;
    private String especialidad;
}
