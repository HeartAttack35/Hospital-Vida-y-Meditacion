package com.hospital_vm.cl.hospital_vm.service;

import com.hospital_vm.cl.hospital_vm.model.FichaPaciente;
import com.hospital_vm.cl.hospital_vm.repository.FichaPacienteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class FichaPacienteService {

    @Autowired
    private FichaPacienteRepository fichaPacienteRepository;

    public List<FichaPaciente> findAll() {
        return fichaPacienteRepository.findAll();
    }

    public FichaPaciente findById(Integer id) {
        return fichaPacienteRepository.findById(id).orElse(null);
    }

    public FichaPaciente save(FichaPaciente ficha) {
        return fichaPacienteRepository.save(ficha);
    }

    public void delete(Integer id) {
        fichaPacienteRepository.deleteById(id);
    }
}
