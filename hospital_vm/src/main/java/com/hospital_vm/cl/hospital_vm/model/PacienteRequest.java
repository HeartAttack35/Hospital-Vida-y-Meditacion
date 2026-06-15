package com.hospital_vm.cl.hospital_vm.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PacienteRequest {
    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 100, message = "El nombre no puede exceder los 100 caracteres.")
    private String nombreCompleto;

    @NotBlank(message = "El RUN es obligatorio")
    private String run;
}