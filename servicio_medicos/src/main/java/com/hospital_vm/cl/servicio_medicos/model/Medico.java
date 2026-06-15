package com.hospital_vm.cl.servicio_medicos.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "medico")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMedico;

    @Column(name = "run_medico", length = 10, nullable = false, unique = true)
    private String runMedico;

    @Column(name = "nombre_completo", length = 100, nullable = false)
    private String nombreCompleto;

    @Column(length = 100)
    private String especialidad;

    @Column(name = "jefe_turno", length = 1)
    private String jefeTurno;
}
