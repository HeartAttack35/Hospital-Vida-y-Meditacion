package com.hospital_vm.cl.hospital_vm.service;

import com.hospital_vm.cl.hospital_vm.model.Atencion;
import com.hospital_vm.cl.hospital_vm.client.MedicoClient;
import com.hospital_vm.cl.hospital_vm.dto.MedicoDTO;
import com.hospital_vm.cl.hospital_vm.repository.AtencionRepository;
import com.hospital_vm.cl.hospital_vm.dto.AtencionDetalleDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
@Transactional
public class AtencionService {

    @Autowired
    private AtencionRepository atencionRepository;

    @Autowired
    private MedicoClient medicoClient;

    public List<Atencion> findAll() {
        return atencionRepository.findAll();
    }

    public Atencion findById(Integer id) {
        return atencionRepository.findById(id).orElse(null);
    }

    public Atencion save(Atencion atencion) {
        return atencionRepository.save(atencion);
    }

    public void delete(Integer id) {
        atencionRepository.deleteById(id);
    }

    public List<Atencion> findByIdMedico(Integer idMedico) {
        return atencionRepository.findByIdMedico(idMedico);
    }

    public List<Atencion> obtenerAtencionesPorFecha(LocalDate fecha) {
        return atencionRepository.findByFechaAtencion(fecha);
    }

    public List<Atencion> obtenerAtencionesPorPaciente(Integer idPaciente) {
        return atencionRepository.findByPacienteId(idPaciente);
    }

    public List<AtencionRepository.CostoPorTipoUsuario> obtenerCostosAgrupados() {
        return atencionRepository.reporteCostosAgrupados();
    }

    @GetMapping("/reporte-costos")
    public ResponseEntity<List<AtencionRepository.CostoPorTipoUsuario>> reporteCostos() {
        List<AtencionRepository.CostoPorTipoUsuario> reporte = atencionRepository.reporteCostosAgrupados();
        if (reporte.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(reporte);
    }

    public void obtenerDetalleAtencion(Integer idAtencion) {
        Atencion atencion = atencionRepository.findById(idAtencion).orElseThrow();

        MedicoDTO medico = medicoClient.getById(atencion.getIdMedico());

        System.out.println("Atención ID: " + atencion.getId());
        System.out.println("Atendido por: " + medico.getNombreCompleto() + " " + medico.getApellido());
        System.out.println("Especialidad: " + medico.getEspecialidad());
    }

    public AtencionDetalleDTO obtenerDetalleConMedico(Integer idAtencion) {
        Atencion atencion = atencionRepository.findById(idAtencion)
                .orElseThrow(() -> new RuntimeException("Atención no encontrada"));

        MedicoDTO medico = medicoClient.getById(atencion.getIdMedico());

        AtencionDetalleDTO detalle = new AtencionDetalleDTO();
        detalle.setIdAtencion(atencion.getId());
        detalle.setFechaAtencion(atencion.getFechaAtencion());
        detalle.setComentario(atencion.getComentario());
        detalle.setCosto(atencion.getCosto());
        detalle.setMedico(medico);

        return detalle;
    }
}
