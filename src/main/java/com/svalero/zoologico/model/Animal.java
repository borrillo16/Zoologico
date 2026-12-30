package com.svalero.zoologico.model;

import java.io.Serializable;
import java.time.LocalDate;

public class Animal implements Serializable {

    private String nombreCientifico;
    private String especie;
    private LocalDate fechaNacimiento;
    private String sexo;
    private String codigo;

    public Animal() {}

    public Animal(String nombreCientifico, String especie, LocalDate fechaNacimiento, String sexo, String codigo) {
        this.nombreCientifico = nombreCientifico;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.sexo = sexo;
        this.codigo = codigo;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }
    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }
    public String getEspecie() {
        return especie;
    }
    public void setEspecie(String especie) {
        this.especie = especie;
    }
    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }
    public String getSexo () {
        return sexo;
    }
    public void setSexo (String sexo) {
        this.sexo = sexo;
    }
    public String getCodigo() {
        return codigo;
    }
}
