package com.products.backend.controller;
import com.products.backend.dto.MotoVentaDTO;
import com.products.backend.service.MotoVentaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/inventario") @CrossOrigin(origins="*")
public class MotoVentaController {
    @Autowired private MotoVentaService service;
    @PostMapping public ResponseEntity<MotoVentaDTO> crear(@Valid @RequestBody MotoVentaDTO dto){ return ResponseEntity.status(201).body(service.crear(dto)); }
    @GetMapping public ResponseEntity<List<MotoVentaDTO>> listar(){ return ResponseEntity.ok(service.listarTodas()); }
    @GetMapping("/disponibles") public ResponseEntity<List<MotoVentaDTO>> disponibles(){ return ResponseEntity.ok(service.disponibles()); }
    @GetMapping("/{id}") public ResponseEntity<MotoVentaDTO> obtener(@PathVariable Long id){ return ResponseEntity.ok(service.obtenerPorId(id)); }
    @PutMapping("/{id}") public ResponseEntity<MotoVentaDTO> actualizar(@PathVariable Long id, @Valid @RequestBody MotoVentaDTO dto){ return ResponseEntity.ok(service.actualizar(id,dto)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){ service.eliminar(id); return ResponseEntity.noContent().build(); }
}