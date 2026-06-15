package com.hospital_vm.cl.hospital_vm.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "atencion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Atencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "La fecha de atención es obligatoria")
    @Column(name = "fecha_atencion", nullable = false)
    private LocalDate fechaAtencion;

    @NotNull(message = "El costo es obligatorio")
    @Min(value = 0, message = "El costo debe ser mayor o igual a cero")
    private Double costo;

    @Size(max = 300, message = "El comentario no puede superar los 300 caracteres")
    private String comentario;

    @NotNull(message = "El paciente es obligatorio")
    @ManyToOne
    @JoinColumn(name = "id_paciente", nullable = false)
    @JsonIgnoreProperties("atenciones")
    private Paciente paciente;

    @NotNull(message = "El id del médico es obligatorio")
    @Column(name = "id_medico", nullable = false)
    private Integer idMedico;
}