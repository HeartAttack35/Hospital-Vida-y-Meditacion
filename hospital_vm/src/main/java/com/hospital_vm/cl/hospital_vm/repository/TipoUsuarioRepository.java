package com.hospital_vm.cl.hospital_vm.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hospital_vm.cl.hospital_vm.model.TipoUsuario;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoUsuarioRepository extends JpaRepository <TipoUsuario, Integer>{
}
