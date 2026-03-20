package com.products.backend.repository;
import com.products.backend.model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDate;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    long countByFechaBetween(LocalDate inicio, LocalDate fin);
    @Query("SELECT COALESCE(SUM(v.precioFinal),0) FROM Venta v WHERE v.fecha BETWEEN :inicio AND :fin")
    BigDecimal sumIngresosByFecha(LocalDate inicio, LocalDate fin);
}