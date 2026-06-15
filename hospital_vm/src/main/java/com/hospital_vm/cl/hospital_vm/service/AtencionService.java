package com.hospital_vm.cl.hospital_vm.service;

import com.hospital_vm.cl.hospital_vm.client.MedicoClient;
import com.hospital_vm.cl.hospital_vm.dto.AtencionDetalleDTO;
import com.hospital_vm.cl.hospital_vm.dto.MedicoDTO;
import com.hospital_vm.cl.hospital_vm.exception.BadRequestException;
import com.hospital_vm.cl.hospital_vm.exception.EntityNotFoundException;
import com.hospital_vm.cl.hospital_vm.exception.RemoteServiceException;
import com.hospital_vm.cl.hospital_vm.model.Atencion;
import com.hospital_vm.cl.hospital_vm.repository.AtencionRepository;
import feign.FeignException;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class AtencionService {

    private static final Logger log = LoggerFactory.getLogger(AtencionService.class);

    @Autowired
    private AtencionRepository atencionRepository;

    @Autowired
    private MedicoClient medicoClient;

    public List<Atencion> findAll() {
        log.debug("Listando todas las atenciones");
        return atencionRepository.findAll();
    }

    public Atencion findById(Integer id) {
        log.debug("Buscando atención con id={}", id);
        return atencionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Atención no encontrada con id " + id));
    }

    public Atencion save(Atencion atencion) {
        validate(atencion);
        log.info("Guardando atención para paciente id={}", atencion.getPaciente() != null ? atencion.getPaciente().getId() : null);
        return atencionRepository.save(atencion);
    }

    public Atencion update(Integer id, Atencion atencion) {
        Atencion existing = findById(id);
        existing.setFechaAtencion(atencion.getFechaAtencion());
        existing.setCosto(atencion.getCosto());
        existing.setComentario(atencion.getComentario());
        existing.setPaciente(atencion.getPaciente());
        existing.setIdMedico(atencion.getIdMedico());
        validate(existing);
        log.info("Actualizando atención id={}", id);
        return atencionRepository.save(existing);
    }

    public void delete(Integer id) {
        log.info("Eliminando atención id={}", id);
        try {
            atencionRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new EntityNotFoundException("Atención no encontrada con id " + id);
        }
    }

    public List<Atencion> findByIdMedico(Integer idMedico) {
        if (idMedico == null) {
            throw new BadRequestException("El id del médico es obligatorio");
        }
        log.debug("Listando atenciones del médico id={}", idMedico);
        return atencionRepository.findByIdMedico(idMedico);
    }

    public List<Atencion> obtenerAtencionesPorFecha(LocalDate fecha) {
        if (fecha == null) {
            throw new BadRequestException("La fecha es obligatoria");
        }
        log.debug("Listando atenciones por fecha={}", fecha);
        return atencionRepository.findByFechaAtencion(fecha);
    }

    public List<Atencion> obtenerAtencionesPorPaciente(Integer idPaciente) {
        if (idPaciente == null) {
            throw new BadRequestException("El id del paciente es obligatorio");
        }
        log.debug("Listando atenciones del paciente id={}", idPaciente);
        return atencionRepository.findByPacienteId(idPaciente);
    }

    public List<AtencionRepository.CostoPorTipoUsuario> obtenerCostosAgrupados() {
        log.debug("Obteniendo reporte de costos por tipo de usuario");
        return atencionRepository.reporteCostosAgrupados();
    }

    public AtencionDetalleDTO obtenerDetalleConMedico(Integer idAtencion) {
        Atencion atencion = findById(idAtencion);
        try {
            MedicoDTO medico = medicoClient.getById(atencion.getIdMedico());
            AtencionDetalleDTO detalle = new AtencionDetalleDTO();
            detalle.setIdAtencion(atencion.getId());
            detalle.setFechaAtencion(atencion.getFechaAtencion());
            detalle.setComentario(atencion.getComentario());
            detalle.setCosto(atencion.getCosto());
            detalle.setMedico(medico);
            log.info("Detalle de atención calculado para id={}", idAtencion);
            return detalle;
        } catch (FeignException ex) {
            log.error("Fallo al consultar servicio de médicos para atencionId={}: {}", idAtencion, ex.getMessage());
            throw new RemoteServiceException("Error al obtener datos del médico", ex);
        }
    }

    private void validate(Atencion atencion) {
        if (atencion == null) {
            throw new BadRequestException("La atención no puede ser nula");
        }
        if (atencion.getFechaAtencion() == null) {
            throw new BadRequestException("La fecha de atención es obligatoria");
        }
        if (atencion.getCosto() == null || atencion.getCosto() < 0) {
            throw new BadRequestException("El costo de la atención debe ser mayor o igual a cero");
        }
        if (atencion.getPaciente() == null || atencion.getPaciente().getId() == null) {
            throw new BadRequestException("El paciente asociado a la atención es obligatorio");
        }
        if (atencion.getIdMedico() == null) {
            throw new BadRequestException("El id del médico es obligatorio");
        }
    }
}
