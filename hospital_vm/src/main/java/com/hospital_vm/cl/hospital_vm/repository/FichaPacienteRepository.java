package com.hospital_vm.cl.hospital_vm.repository;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital_vm.cl.hospital_vm.model.FichaPaciente;

@Repository
public interface FichaPacienteRepository extends JpaRepository<FichaPaciente, Integer> {
}
