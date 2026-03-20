package com.products.backend.model;

import com.products.backend.model.enums.MetodoPago;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "ventas")
public class Venta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fecha;
    @Column(precision = 12, scale = 2) private BigDecimal precioFinal;
    @Enumerated(EnumType.STRING) private MetodoPago metodoPago;
    private String observaciones;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "cliente_id") private Cliente cliente;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "moto_venta_id") private MotoVenta motoVenta;
    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "empleado_id") private Empleado empleado;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public LocalDate getFecha(){return fecha;} public void setFecha(LocalDate f){this.fecha=f;}
    public BigDecimal getPrecioFinal(){return precioFinal;} public void setPrecioFinal(BigDecimal p){this.precioFinal=p;}
    public MetodoPago getMetodoPago(){return metodoPago;} public void setMetodoPago(MetodoPago m){this.metodoPago=m;}
    public String getObservaciones(){return observaciones;} public void setObservaciones(String o){this.observaciones=o;}
    public Cliente getCliente(){return cliente;} public void setCliente(Cliente c){this.cliente=c;}
    public MotoVenta getMotoVenta(){return motoVenta;} public void setMotoVenta(MotoVenta m){this.motoVenta=m;}
    public Empleado getEmpleado(){return empleado;} public void setEmpleado(Empleado e){this.empleado=e;}
}