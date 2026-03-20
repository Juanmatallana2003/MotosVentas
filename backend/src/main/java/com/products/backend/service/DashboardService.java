package com.products.backend.service;
import com.products.backend.dto.DashboardStatsDTO;
import com.products.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;

@Service @Transactional
public class DashboardService {
    @Autowired private ClienteRepository clienteRepo;
    @Autowired private MotoVentaRepository motoRepo;
    @Autowired private VentaRepository ventaRepo;

    public DashboardStatsDTO obtenerStats(){
        DashboardStatsDTO s=new DashboardStatsDTO();
        s.setTotalClientes(clienteRepo.count());
        s.setMotosDisponibles(motoRepo.countByEstado(com.products.backend.model.enums.EstadoMotoVenta.DISPONIBLE));
        s.setTotalInventario(motoRepo.count());
        LocalDate inicio=LocalDate.now().withDayOfMonth(1);
        LocalDate fin=LocalDate.now();
        s.setVentasMes(ventaRepo.countByFechaBetween(inicio,fin));
        BigDecimal ingresos=ventaRepo.sumIngresosByFecha(inicio,fin);
        s.setIngresosMes(ingresos!=null?ingresos:BigDecimal.ZERO);
        return s;
    }
}