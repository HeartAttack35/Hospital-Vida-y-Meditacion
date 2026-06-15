package com.hospital_vm.cl.hospital_vm.model;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ErrorResponse {
    private String mensaje;
    private String detalle;
    private int status;
    private LocalDateTime timestamp;
}
