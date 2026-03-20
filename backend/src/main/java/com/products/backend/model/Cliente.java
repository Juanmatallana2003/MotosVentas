package com.products.backend.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.*;

@Entity
@Table(name = "clientes")
public class Cliente {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nombre;
    @NotBlank private String apellido;
    @Email @Column(unique = true) private String email;
    private String telefono;
    @Column(unique = true) private String cedula;
    private String direccion;
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Venta> ventas = new ArrayList<>();

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNombre(){return nombre;} public void setNombre(String n){this.nombre=n;}
    public String getApellido(){return apellido;} public void setApellido(String a){this.apellido=a;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getTelefono(){return telefono;} public void setTelefono(String t){this.telefono=t;}
    public String getCedula(){return cedula;} public void setCedula(String c){this.cedula=c;}
    public String getDireccion(){return direccion;} public void setDireccion(String d){this.direccion=d;}
    public List<Venta> getVentas(){return ventas;} public void setVentas(List<Venta> v){this.ventas=v;}
}