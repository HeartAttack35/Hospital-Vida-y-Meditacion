package com.hospital_vm.cl.hospital_vm.controller;

import com.hospital_vm.cl.hospital_vm.model.Paciente;
import com.hospital_vm.cl.hospital_vm.model.PacienteRequest;
import com.hospital_vm.cl.hospital_vm.service.PacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @GetMapping
    public ResponseEntity<List<Paciente>> listar() {
        List<Paciente> pacientes = pacienteService.findAll();
        if (pacientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(pacientes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Paciente> buscar(@PathVariable Integer id) {
        try {
            Paciente paciente = pacienteService.findById(id);
            if (paciente != null) {
                return ResponseEntity.ok(paciente);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Paciente> actualizar(@PathVariable Integer id, @RequestBody Paciente paciente) {
        try {
            Paciente pac = pacienteService.findById(id);
            if (pac != null) {
                pac.setRun(paciente.getRun());
                pac.setNombre(paciente.getNombre());
                pac.setApellidos(paciente.getApellidos());
                pac.setFechaNacimiento(paciente.getFechaNacimiento());
                pac.setCorreo(paciente.getCorreo());
                pac.setTipoUsuario(paciente.getTipoUsuario());
                pacienteService.save(pac);
                return ResponseEntity.ok(pac);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            pacienteService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/historial")
    public ResponseEntity<Paciente> historialCompletoPaciente(@PathVariable Integer id) {
        Paciente paciente = pacienteService.findById(id);
        if (paciente != null) {
            return ResponseEntity.ok(paciente);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Paciente> crear(@Valid @RequestBody PacienteRequest request) {
        Paciente paciente = new Paciente();
        paciente.setNombre(request.getNombreCompleto());
        paciente.setRun(request.getRun());
        Paciente creado = pacienteService.save(paciente);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
}