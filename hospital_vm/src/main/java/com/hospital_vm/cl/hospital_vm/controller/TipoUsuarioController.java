package com.hospital_vm.cl.hospital_vm.controller;

import com.hospital_vm.cl.hospital_vm.model.TipoUsuario;
import com.hospital_vm.cl.hospital_vm.service.TipoUsuarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/tipos-usuario")
public class TipoUsuarioController {

    @Autowired
    private TipoUsuarioService tipoService;

    @GetMapping
    public ResponseEntity<List<TipoUsuario>> listar() {
        List<TipoUsuario> tipos = tipoService.findAll();
        if (tipos.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(tipos);
    }

    @PostMapping
    public ResponseEntity<TipoUsuario> guardar(@Valid @RequestBody TipoUsuario tipoUsuario) {
        TipoUsuario t = tipoService.save(tipoUsuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(t);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoUsuario> buscar(@PathVariable Integer id) {
        return ResponseEntity.ok(tipoService.findById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoUsuario> actualizar(@PathVariable Integer id, @Valid @RequestBody TipoUsuario tipoUsuario) {
        TipoUsuario actualizado = tipoService.update(id, tipoUsuario);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        tipoService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
