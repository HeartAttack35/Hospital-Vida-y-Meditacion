package com.hospital_vm.cl.hospital_vm.service;

import com.hospital_vm.cl.hospital_vm.exception.BadRequestException;
import com.hospital_vm.cl.hospital_vm.exception.EntityNotFoundException;
import com.hospital_vm.cl.hospital_vm.model.Paciente;
import com.hospital_vm.cl.hospital_vm.model.PacienteRequest;
import com.hospital_vm.cl.hospital_vm.model.TipoUsuario;
import com.hospital_vm.cl.hospital_vm.repository.PacienteRepository;
import com.hospital_vm.cl.hospital_vm.repository.TipoUsuarioRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    private static final Logger log = LoggerFactory.getLogger(PacienteService.class);

    public List<Paciente> findAll() {
        log.debug("Listando pacientes");
        return pacienteRepository.findAll();
    }

    public Paciente findById(Integer id) {
        log.debug("Buscando paciente id={}", id);
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Paciente no encontrado con id " + id));
    }

    public Paciente create(PacienteRequest request) {
        log.info("Creando paciente con RUN={}", request.getRun());
        return pacienteRepository.save(mapRequestToPaciente(request));
    }

    public Paciente update(Integer id, PacienteRequest request) {
        Paciente paciente = findById(id);
        paciente.setRun(request.getRun());
        paciente.setNombre(request.getNombre());
        paciente.setApellidos(request.getApellidos());
        paciente.setFechaNacimiento(request.getFechaNacimiento());
        paciente.setCorreo(request.getCorreo());
        paciente.setTipoUsuario(getTipoUsuario(request.getTipoUsuarioId()));
        log.info("Actualizando paciente id={}", id);
        return pacienteRepository.save(paciente);
    }

    public void delete(Integer id) {
        log.info("Eliminando paciente id={}", id);
        try {
            pacienteRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new EntityNotFoundException("Paciente no encontrado con id " + id);
        }
    }

    private Paciente mapRequestToPaciente(PacienteRequest request) {
        Paciente paciente = new Paciente();
        paciente.setRun(request.getRun());
        paciente.setNombre(request.getNombre());
        paciente.setApellidos(request.getApellidos());
        paciente.setFechaNacimiento(request.getFechaNacimiento());
        paciente.setCorreo(request.getCorreo());
        paciente.setTipoUsuario(getTipoUsuario(request.getTipoUsuarioId()));
        return paciente;
    }

    private TipoUsuario getTipoUsuario(Integer tipoUsuarioId) {
        if (tipoUsuarioId == null) {
            throw new BadRequestException("El tipo de usuario es obligatorio");
        }
        return tipoUsuarioRepository.findById(tipoUsuarioId)
                .orElseThrow(() -> new BadRequestException("Tipo de usuario no válido"));
    }
}
