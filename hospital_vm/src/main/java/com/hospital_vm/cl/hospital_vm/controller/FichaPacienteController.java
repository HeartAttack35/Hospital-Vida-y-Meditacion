package com.hospital_vm.cl.hospital_vm.controller;

import com.hospital_vm.cl.hospital_vm.model.FichaPaciente;
import com.hospital_vm.cl.hospital_vm.service.FichaPacienteService;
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
    public ResponseEntity<FichaPaciente> guardar(@RequestBody FichaPaciente ficha) {
        FichaPaciente f = fichaService.save(ficha);
        return ResponseEntity.status(HttpStatus.CREATED).body(f);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FichaPaciente> buscar(@PathVariable Integer id) {
        try {
            FichaPaciente f = fichaService.findById(id);
            if (f != null) return ResponseEntity.ok(f);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<FichaPaciente> actualizar(@PathVariable Integer id, @RequestBody FichaPaciente ficha) {
        try {
            FichaPaciente f = fichaService.findById(id);
            if (f != null) {
                f.setDatosPersonales(ficha.getDatosPersonales());
                f.setDatosPersonales2(ficha.getDatosPersonales2());
                f.setDatosPersonales3(ficha.getDatosPersonales3());
                f.setDatosPersonales4(ficha.getDatosPersonales4());
                f.setDatosPersonales5(ficha.getDatosPersonales5());
                f.setPaciente(ficha.getPaciente());
                fichaService.save(f);
                return ResponseEntity.ok(f);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            fichaService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
