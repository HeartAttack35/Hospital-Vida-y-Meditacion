package com.hospital_vm.cl.hospital_vm.service;

import com.hospital_vm.cl.hospital_vm.exception.EntityNotFoundException;
import com.hospital_vm.cl.hospital_vm.model.FichaPaciente;
import com.hospital_vm.cl.hospital_vm.repository.FichaPacienteRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class FichaPacienteService {

    @Autowired
    private FichaPacienteRepository fichaPacienteRepository;

    private static final Logger log = LoggerFactory.getLogger(FichaPacienteService.class);

    public List<FichaPaciente> findAll() {
        log.debug("Listando fichas de paciente");
        return fichaPacienteRepository.findAll();
    }

    public FichaPaciente findById(Integer id) {
        log.debug("Buscando ficha de paciente id={}", id);
        return fichaPacienteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ficha de paciente no encontrada con id " + id));
    }

    public FichaPaciente save(FichaPaciente ficha) {
        log.info("Guardando ficha de paciente id={}", ficha.getIdPaciente());
        return fichaPacienteRepository.save(ficha);
    }

    public FichaPaciente update(Integer id, FichaPaciente ficha) {
        FichaPaciente existing = findById(id);
        existing.setDatosPersonales(ficha.getDatosPersonales());
        existing.setDatosPersonales2(ficha.getDatosPersonales2());
        existing.setDatosPersonales3(ficha.getDatosPersonales3());
        existing.setDatosPersonales4(ficha.getDatosPersonales4());
        existing.setDatosPersonales5(ficha.getDatosPersonales5());
        existing.setPaciente(ficha.getPaciente());
        log.info("Actualizando ficha de paciente id={}", id);
        return fichaPacienteRepository.save(existing);
    }

    public void delete(Integer id) {
        log.info("Eliminando ficha de paciente id={}", id);
        try {
            fichaPacienteRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new EntityNotFoundException("Ficha de paciente no encontrada con id " + id);
        }
    }
}
