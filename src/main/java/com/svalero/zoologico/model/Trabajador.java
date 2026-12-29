package com.svalero.zoologico.model;

import java.io.Serializable;

public class Trabajador implements Serializable {

    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private float salario;
    private int experiencia;

    public Trabajador() {}

    public Trabajador(String nombre, String apellido, String dni, String email, float salario, int experiencia) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.email = email;
        this.salario = salario;
        this.experiencia = experiencia;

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
    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public float getSalario(){
        return salario;
    }
    public void setSalario(float salario){
        this.salario = salario;
    }
    public int getExperiencia(){
        return experiencia;
    }
    public void setExperiencia(int experiencia){
        this.experiencia = experiencia;
    }

}


