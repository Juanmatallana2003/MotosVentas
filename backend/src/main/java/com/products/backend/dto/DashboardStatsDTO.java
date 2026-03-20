package com.products.backend.dto;
import java.math.BigDecimal;

public class DashboardStatsDTO {
    private long totalClientes;
    private long motosDisponibles;
    private long totalInventario;
    private long ventasMes;
    private BigDecimal ingresosMes;

    public long getTotalClientes(){return totalClientes;} public void setTotalClientes(long t){this.totalClientes=t;}
    public long getMotosDisponibles(){return motosDisponibles;} public void setMotosDisponibles(long t){this.motosDisponibles=t;}
    public long getTotalInventario(){return totalInventario;} public void setTotalInventario(long t){this.totalInventario=t;}
    public long getVentasMes(){return ventasMes;} public void setVentasMes(long t){this.ventasMes=t;}
    public BigDecimal getIngresosMes(){return ingresosMes;} public void setIngresosMes(BigDecimal i){this.ingresosMes=i;}
}