package com.hospital_vm.cl.hospital_vm.service;

import com.hospital_vm.cl.hospital_vm.exception.EntityNotFoundException;
import com.hospital_vm.cl.hospital_vm.model.TipoUsuario;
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
public class TipoUsuarioService {

    @Autowired
    private TipoUsuarioRepository tipoUsuarioRepository;

    private static final Logger log = LoggerFactory.getLogger(TipoUsuarioService.class);

    public List<TipoUsuario> findAll() {
        log.debug("Listando tipos de usuario");
        return tipoUsuarioRepository.findAll();
    }

    public TipoUsuario findById(Integer id) {
        log.debug("Buscando tipo de usuario id={}", id);
        return tipoUsuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Tipo de usuario no encontrado con id " + id));
    }

    public TipoUsuario save(TipoUsuario tipoUsuario) {
        log.info("Guardando tipo de usuario: {}", tipoUsuario.getNombre());
        return tipoUsuarioRepository.save(tipoUsuario);
    }

    public TipoUsuario update(Integer id, TipoUsuario tipoUsuario) {
        TipoUsuario existing = findById(id);
        existing.setNombre(tipoUsuario.getNombre());
        log.info("Actualizando tipo de usuario id={}", id);
        return tipoUsuarioRepository.save(existing);
    }

    public void delete(Integer id) {
        log.info("Eliminando tipo de usuario id={}", id);
        try {
            tipoUsuarioRepository.deleteById(id);
        } catch (EmptyResultDataAccessException ex) {
            throw new EntityNotFoundException("Tipo de usuario no encontrado con id " + id);
        }
    }
}
