package com.belen.ventasbelen.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table (name = "clientes")

public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String rut;

    private String nombre; 

    private String correo;

    private String telefono;

    private String direccion;

    private LocalDate fechaRegistro;

    public Cliente(){
    }
    public Long getId(){
        return id;
    }
    public String getRut(){
        return rut;
    }
    public void setRut(String rut){
        this.rut = rut;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getCorreo(){
        return correo;
    }
    public void setCorreo(String correo){
        this.correo = correo;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    public String getDireccion(){
        return direccion;
    }
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    public LocalDate getfechaRegistro(){
        return fechaRegistro;
    }
    public void setfechaRegistro(LocalDate fechaRegistro){
        this.fechaRegistro = fechaRegistro;
    }
}