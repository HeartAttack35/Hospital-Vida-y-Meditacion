package com.hospital_vm.cl.servicio_medicos.service;

import com.hospital_vm.cl.servicio_medicos.model.Medico;
import com.hospital_vm.cl.servicio_medicos.repository.MedicoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@Transactional
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public List<Medico> findAll() {
        return medicoRepository.findAll();
    }

    public Medico findById(Integer id) {
        return medicoRepository.findById(id).orElse(null);
    }

    public Medico save(Medico medico) {
        return medicoRepository.save(medico);
    }

    public void delete(Integer id) {
        medicoRepository.deleteById(id);
    }
}

