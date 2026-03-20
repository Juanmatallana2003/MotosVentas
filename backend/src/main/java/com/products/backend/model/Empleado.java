package com.products.backend.model;

import com.products.backend.model.enums.CargoEmpleado;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "empleados")
public class Empleado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String nombre;
    @NotBlank private String apellido;
    @Enumerated(EnumType.STRING) private CargoEmpleado cargo;
    private String email, telefono;
    private boolean activo = true;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNombre(){return nombre;} public void setNombre(String n){this.nombre=n;}
    public String getApellido(){return apellido;} public void setApellido(String a){this.apellido=a;}
    public CargoEmpleado getCargo(){return cargo;} public void setCargo(CargoEmpleado c){this.cargo=c;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getTelefono(){return telefono;} public void setTelefono(String t){this.telefono=t;}
    public boolean isActivo(){return activo;} public void setActivo(boolean a){this.activo=a;}
}