package com.hospital_vm.cl.servicio_medicos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital_vm.cl.servicio_medicos.model.Medico;
import org.springframework.stereotype.Repository;

@Repository
public interface MedicoRepository extends JpaRepository <Medico, Integer> {
}
