package com.products.backend.controller;
import com.products.backend.dto.EmpleadoDTO;
import com.products.backend.service.EmpleadoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/empleados") @CrossOrigin(origins="*")
public class EmpleadoController {
    @Autowired private EmpleadoService service;
    @PostMapping public ResponseEntity<EmpleadoDTO> crear(@Valid @RequestBody EmpleadoDTO dto){ return ResponseEntity.status(201).body(service.crear(dto)); }
    @GetMapping public ResponseEntity<List<EmpleadoDTO>> listar(){ return ResponseEntity.ok(service.listarTodos()); }
    @GetMapping("/activos") public ResponseEntity<List<EmpleadoDTO>> activos(){ return ResponseEntity.ok(service.listarActivos()); }
    @GetMapping("/{id}") public ResponseEntity<EmpleadoDTO> obtener(@PathVariable Long id){ return ResponseEntity.ok(service.obtenerPorId(id)); }
    @PutMapping("/{id}") public ResponseEntity<EmpleadoDTO> actualizar(@PathVariable Long id, @Valid @RequestBody EmpleadoDTO dto){ return ResponseEntity.ok(service.actualizar(id,dto)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){ service.eliminar(id); return ResponseEntity.noContent().build(); }
}