package com.products.backend.controller;
import com.products.backend.dto.ClienteDTO;
import com.products.backend.service.ClienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/clientes") @CrossOrigin(origins="*")
public class ClienteController {
    @Autowired private ClienteService service;
    @PostMapping public ResponseEntity<ClienteDTO> crear(@Valid @RequestBody ClienteDTO dto){ return ResponseEntity.status(201).body(service.crear(dto)); }
    @GetMapping public ResponseEntity<List<ClienteDTO>> listar(){ return ResponseEntity.ok(service.listarTodos()); }
    @GetMapping("/{id}") public ResponseEntity<ClienteDTO> obtener(@PathVariable Long id){ return ResponseEntity.ok(service.obtenerPorId(id)); }
    @PutMapping("/{id}") public ResponseEntity<ClienteDTO> actualizar(@PathVariable Long id, @Valid @RequestBody ClienteDTO dto){ return ResponseEntity.ok(service.actualizar(id,dto)); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){ service.eliminar(id); return ResponseEntity.noContent().build(); }
}