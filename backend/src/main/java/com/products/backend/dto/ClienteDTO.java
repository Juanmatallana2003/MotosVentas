package com.products.backend.dto;
import jakarta.validation.constraints.*;

public class ClienteDTO {
    private Long id;
    @NotBlank(message="El nombre es obligatorio") private String nombre;
    @NotBlank(message="El apellido es obligatorio") private String apellido;
    @Email private String email;
    private String telefono, cedula, direccion;

    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getNombre(){return nombre;} public void setNombre(String n){this.nombre=n;}
    public String getApellido(){return apellido;} public void setApellido(String a){this.apellido=a;}
    public String getEmail(){return email;} public void setEmail(String e){this.email=e;}
    public String getTelefono(){return telefono;} public void setTelefono(String t){this.telefono=t;}
    public String getCedula(){return cedula;} public void setCedula(String c){this.cedula=c;}
    public String getDireccion(){return direccion;} public void setDireccion(String d){this.direccion=d;}
}