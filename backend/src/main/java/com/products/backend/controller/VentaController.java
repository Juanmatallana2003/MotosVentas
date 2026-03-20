package com.products.backend.controller;
import com.products.backend.dto.VentaDTO;
import com.products.backend.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/ventas") @CrossOrigin(origins="*")
public class VentaController {
    @Autowired private VentaService service;
    @PostMapping public ResponseEntity<VentaDTO> crear(@Valid @RequestBody VentaDTO dto){ return ResponseEntity.status(201).body(service.crear(dto)); }
    @GetMapping public ResponseEntity<List<VentaDTO>> listar(){ return ResponseEntity.ok(service.listarTodas()); }
    @GetMapping("/{id}") public ResponseEntity<VentaDTO> obtener(@PathVariable Long id){ return ResponseEntity.ok(service.obtenerPorId(id)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){ service.eliminar(id); return ResponseEntity.noContent().build(); }
}