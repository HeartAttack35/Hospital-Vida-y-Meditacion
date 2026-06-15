package com.hospital_vm.cl.hospital_vm.repository;

import com.hospital_vm.cl.hospital_vm.model.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Date;


@Repository
public interface AtencionRepository extends JpaRepository<Atencion, Integer> {

    // Interfaz para dar formato al resultado JSON
    public interface CostoPorTipoUsuario {
        String getTipoUsuario();
        Double getTotalCostos();
    }

    // Consulta JPQL que cruza Atencion -> Paciente -> TipoUsuario
    @Query("SELECT t.nombre AS tipoUsuario, SUM(a.costo) AS totalCostos " +
        "FROM Atencion a JOIN a.paciente p JOIN p.tipoUsuario t " +
        "GROUP BY t.nombre")
    List<CostoPorTipoUsuario> reporteCostosAgrupados();

    // Lista de todas las atenciones recibidas por un paciente específico
    List<Atencion> findByPacienteId(Integer idPaciente);

    // Lista de todas las atenciones realizadas por un médico específico
    List<Atencion> findByIdMedico(Integer idMedico);

    // Lista de todas las atenciones agrupadas por Fecha
    List<Atencion> findByFechaAtencion(java.time.LocalDate fechaAtencion);
}
