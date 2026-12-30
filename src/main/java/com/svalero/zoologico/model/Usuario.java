package com.svalero.zoologico.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Usuario  implements Serializable {
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private LocalDate fechaRegistro;
    private boolean bonoAnual;

    public Usuario() {}

    public Usuario(String nombre, String apellido, String dni, String telefono,
                   LocalDate fechaRegistro, boolean bonoAnual) {

        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.telefono = telefono;
        this.fechaRegistro = fechaRegistro;
        this.bonoAnual = bonoAnual;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public String getApellido(){
        return apellido;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public String getDni(){
        return dni;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    public LocalDate getFechaRegistro(){
        return fechaRegistro;
    }
    public void setFechaRegistro(LocalDate fechaRegistro){
        this.fechaRegistro = fechaRegistro;
    }
    public boolean isBonoAnual(){
        return bonoAnual;
    }
    public void setBonoAnual(boolean bonoAnual){
        this.bonoAnual = bonoAnual;
    }
}
