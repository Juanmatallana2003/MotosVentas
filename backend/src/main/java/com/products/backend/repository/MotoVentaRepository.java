package com.products.backend.repository;
import com.products.backend.model.MotoVenta;
import com.products.backend.model.enums.EstadoMotoVenta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MotoVentaRepository extends JpaRepository<MotoVenta, Long> {
    List<MotoVenta> findByEstado(EstadoMotoVenta estado);
    long countByEstado(EstadoMotoVenta estado);
}