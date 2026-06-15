package com.hospital_vm.cl.servicio_medicos.controller;

import com.hospital_vm.cl.servicio_medicos.model.Medico;
import com.hospital_vm.cl.servicio_medicos.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @GetMapping
    public ResponseEntity<List<Medico>> listar() {
        List<Medico> medicos = medicoService.findAll();
        if (medicos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(medicos);
    }

    @PostMapping
    public ResponseEntity<Medico> guardar(@RequestBody Medico medico) {
        Medico m = medicoService.save(medico);
        return ResponseEntity.status(HttpStatus.CREATED).body(m);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Medico> buscar(@PathVariable Integer id) {
        try {
            Medico medico = medicoService.findById(id);
            if (medico != null) {
                return ResponseEntity.ok(medico);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Medico> actualizar(@PathVariable Integer id, @RequestBody Medico medico) {
        try {
            Medico m = medicoService.findById(id);
            if (m != null) {
                m.setRunMedico(medico.getRunMedico());
                m.setNombreCompleto(medico.getNombreCompleto());
                m.setEspecialidad(medico.getEspecialidad());
                m.setJefeTurno(medico.getJefeTurno());
                medicoService.save(m);
                return ResponseEntity.ok(m);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            medicoService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}