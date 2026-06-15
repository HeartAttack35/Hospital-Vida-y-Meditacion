package com.hospital_vm.cl.hospital_vm.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ficha_paciente")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FichaPaciente {

    @Id
    private Integer idPaciente;

    @Column(name = "datos_personales", length = 100)
    private String datosPersonales;

    @Column(name = "datos_personales_2", length = 100)
    private String datosPersonales2;

    @Column(name = "datos_personales_3", length = 100)
    private String datosPersonales3;

    @Column(name = "datos_personales_4", length = 100)
    private String datosPersonales4;

    @Column(name = "datos_personales_5", length = 100)
    private String datosPersonales5;

    // Relación Uno a Uno con Paciente
    @OneToOne
    @MapsId
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;
}
