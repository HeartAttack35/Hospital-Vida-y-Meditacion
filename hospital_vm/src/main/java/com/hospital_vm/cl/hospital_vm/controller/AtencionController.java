package com.hospital_vm.cl.hospital_vm.controller;

import com.hospital_vm.cl.hospital_vm.model.Atencion;
import com.hospital_vm.cl.hospital_vm.repository.AtencionRepository;
import com.hospital_vm.cl.hospital_vm.service.AtencionService;
import org.springframework.beans.factory.annotation.Autowired;
import com.hospital_vm.cl.hospital_vm.dto.AtencionDetalleDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api/v1/atenciones")
public class AtencionController {

    @Autowired
    private AtencionService atencionService;

    @GetMapping
    public ResponseEntity<List<Atencion>> listar() {
        List<Atencion> atenciones = atencionService.findAll();
        if (atenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(atenciones);
    }

    @PostMapping
    public ResponseEntity<Atencion> guardar(@RequestBody Atencion atencion) {
        Atencion a = atencionService.save(atencion);
        return ResponseEntity.status(HttpStatus.CREATED).body(a);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Atencion> buscar(@PathVariable Integer id) {
        try {
            Atencion atencion = atencionService.findById(id);
            if (atencion != null) {
                return ResponseEntity.ok(atencion);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Atencion> actualizar(@PathVariable Integer id, @RequestBody Atencion atencion) {
        try {
            Atencion a = atencionService.findById(id);
            if (a != null) {
                a.setFechaAtencion(atencion.getFechaAtencion());
                a.setCosto(atencion.getCosto());
                a.setComentario(atencion.getComentario());
                a.setPaciente(atencion.getPaciente());
                a.setIdMedico(atencion.getIdMedico()); 
                
                atencionService.save(a);
                return ResponseEntity.ok(a);
            }
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        try {
            atencionService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/medico/{idMedico}") 
          public ResponseEntity<List<Atencion>> porMedico(Integer idMedico) {
        List<Atencion> lista = atencionService.findByIdMedico(idMedico);
         if (lista.isEmpty()){
              return ResponseEntity.noContent().build();
         }
         return ResponseEntity.ok(lista);
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<Atencion>> listarPorPaciente(@PathVariable Integer idPaciente) {
        List<Atencion> atenciones = atencionService.obtenerAtencionesPorPaciente(idPaciente);
        
        if (atenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(atenciones);
    }

    @GetMapping("/reporte-costos")
    public ResponseEntity<List<AtencionRepository.CostoPorTipoUsuario>> reporteCostos() {
        List<AtencionRepository.CostoPorTipoUsuario> reporte = atencionService.obtenerCostosAgrupados();
        if (reporte == null || reporte.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(reporte);
    }

    @GetMapping("/fecha")
    public ResponseEntity<List<Atencion>> reporteAtencionesPorFecha(
            @RequestParam @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate fecha) {
        
        List<Atencion> atenciones = atencionService.obtenerAtencionesPorFecha(fecha);
        if (atenciones.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(atenciones);
    }

    @GetMapping("/{id}/detalle")
    public ResponseEntity<AtencionDetalleDTO> obtenerDetalleCompleto(@PathVariable Integer id) {
        try {
            AtencionDetalleDTO detalle = atencionService.obtenerDetalleConMedico(id);
            return ResponseEntity.ok(detalle);
        } catch (Exception e) {
            e.printStackTrace(); 
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
