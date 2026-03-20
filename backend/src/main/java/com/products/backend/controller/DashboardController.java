package com.products.backend.controller;
import com.products.backend.dto.DashboardStatsDTO;
import com.products.backend.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/dashboard") @CrossOrigin(origins="*")
public class DashboardController {
    @Autowired private DashboardService service;
    @GetMapping("/stats") public ResponseEntity<DashboardStatsDTO> stats(){ return ResponseEntity.ok(service.obtenerStats()); }
}