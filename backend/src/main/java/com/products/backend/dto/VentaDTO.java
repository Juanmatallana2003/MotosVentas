package com.products.backend.dto;
import com.products.backend.model.enums.MetodoPago;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class VentaDTO {
    private Long id;
    private LocalDate fecha;
    @NotNull private BigDecimal precioFinal;
    private MetodoPago metodoPago;
    private String observaciones;
    @NotNull private Long clienteId;
    private String clienteNombre;
    @NotNull private Long motoVentaId;
    private String motoVentaInfo;
    private Long empleadoId;
    private String empleadoNombre;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public LocalDate getFecha(){return fecha;} public void setFecha(LocalDate f){this.fecha=f;}
    public BigDecimal getPrecioFinal(){return precioFinal;} public void setPrecioFinal(BigDecimal p){this.precioFinal=p;}
    public MetodoPago getMetodoPago(){return metodoPago;} public void setMetodoPago(MetodoPago m){this.metodoPago=m;}
    public String getObservaciones(){return observaciones;} public void setObservaciones(String o){this.observaciones=o;}
    public Long getClienteId(){return clienteId;} public void setClienteId(Long id){this.clienteId=id;}
    public String getClienteNombre(){return clienteNombre;} public void setClienteNombre(String n){this.clienteNombre=n;}
    public Long getMotoVentaId(){return motoVentaId;} public void setMotoVentaId(Long id){this.motoVentaId=id;}
    public String getMotoVentaInfo(){return motoVentaInfo;} public void setMotoVentaInfo(String m){this.motoVentaInfo=m;}
    public Long getEmpleadoId(){return empleadoId;} public void setEmpleadoId(Long id){this.empleadoId=id;}
    public String getEmpleadoNombre(){return empleadoNombre;} public void setEmpleadoNombre(String n){this.empleadoNombre=n;}
}