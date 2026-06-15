package com.hospital_vm.cl.hospital_vm.controller;

import com.hospital_vm.cl.hospital_vm.model.FichaPaciente;
import com.hospital_vm.cl.hospital_vm.service.FichaPacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/fichas")
public class FichaPacienteController {

    @Autowired
    private FichaPacienteService fichaService;

    @GetMapping
    public ResponseEntity<List<FichaPaciente>> listar() {
        List<FichaPaciente> fichas = fichaService.findAll();
        if (fichas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(fichas);
    }

    @PostMapping
    public ResponseEntity<FichaPaciente> guardar(@Valid @RequestBody FichaPaciente ficha) {
        FichaPaciente f = fichaService.save(ficha);
        return ResponseEntity.status(HttpStatus.CREATED).body(f);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FichaPaciente> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(fichaService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FichaPaciente> actualizar(@PathVariable Integer id, @Valid @RequestBody FichaPaciente ficha) {
        FichaPaciente actualizado = fichaService.update(id, ficha);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        fichaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
