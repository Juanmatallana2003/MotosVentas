package com.products.backend.model;

import com.products.backend.model.enums.EstadoMotoVenta;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "motos_venta")
public class MotoVenta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String marca;
    @NotBlank private String modelo;
    private String anio, color, cilindraje, kilometraje;
    @NotNull @Column(precision = 12, scale = 2) private BigDecimal precio;
    @Enumerated(EnumType.STRING) private EstadoMotoVenta estado = EstadoMotoVenta.DISPONIBLE;
    @Column(length = 1000) private String descripcion;
    private String imagenUrl;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getMarca(){return marca;} public void setMarca(String m){this.marca=m;}
    public String getModelo(){return modelo;} public void setModelo(String m){this.modelo=m;}
    public String getAnio(){return anio;} public void setAnio(String a){this.anio=a;}
    public String getColor(){return color;} public void setColor(String c){this.color=c;}
    public String getCilindraje(){return cilindraje;} public void setCilindraje(String c){this.cilindraje=c;}
    public String getKilometraje(){return kilometraje;} public void setKilometraje(String k){this.kilometraje=k;}
    public BigDecimal getPrecio(){return precio;} public void setPrecio(BigDecimal p){this.precio=p;}
    public EstadoMotoVenta getEstado(){return estado;} public void setEstado(EstadoMotoVenta e){this.estado=e;}
    public String getDescripcion(){return descripcion;} public void setDescripcion(String d){this.descripcion=d;}
    public String getImagenUrl(){return imagenUrl;} public void setImagenUrl(String u){this.imagenUrl=u;}
}