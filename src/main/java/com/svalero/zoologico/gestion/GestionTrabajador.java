package com.svalero.zoologico.gestion;

import com.svalero.zoologico.model.Trabajador;

import java.util.ArrayList;

import static com.svalero.zoologico.util.FicheroUtils.cargarTrabajadores;
import static com.svalero.zoologico.util.FicheroUtils.guardarTrabajadores;

public class GestionTrabajador {

    private ArrayList<Trabajador> trabajadores;

    public GestionTrabajador() {
        trabajadores = cargarTrabajadores();
        if (trabajadores == null) {
            trabajadores = new ArrayList<>();
        }
    }


    //TODO registrar trabajadores
    public boolean registrarTrabajador(Trabajador trabajador) {

        if (trabajador == null) {
            return false;
        }
        if (trabajador.getNombre() == null || trabajador.getNombre().trim().isEmpty()) {
            return false;
        }
        if (trabajador.getApellido() == null || trabajador.getApellido().trim().isEmpty()) {
            return false;
        }
        if (trabajador.getDni() == null || trabajador.getDni().trim().isEmpty()) {
            return false;
        }
        if (trabajador.getSalario() <= 0 || trabajador.getExperiencia() < 0) {
            return false;
        }
        if (buscarTrabajador(trabajador.getDni().toLowerCase().trim()) != null){
            return false;
        }

        trabajadores.add(trabajador);
        guardarTrabajadores(trabajadores);
        return true;
    }
    //TODO listar trabajadores
    public ArrayList<Trabajador> listarTrabajadores() {
        return trabajadores;
    }

    //TODO buscar trabajadores por dni
    public Trabajador buscarTrabajador(String dni) {

        if (dni == null || dni.trim().isEmpty()) {
            return null;
        }
        for (Trabajador trabajador : trabajadores) {
            if (trabajador == null || trabajador.getDni() == null) {
                continue;
            }
            if (trabajador.getDni().toLowerCase().trim().equals(dni.toLowerCase().trim())) {
                return trabajador;
            }
        }
        return null;
    }
    //TODO buscar trabajadores por apellido
    public ArrayList<Trabajador> buscarTrabajadorPorApellido(String apellido) {

        ArrayList<Trabajador> resultado = new ArrayList<>();

        if (apellido == null || apellido.trim().isEmpty()) {
            return resultado;
        }

        for  (Trabajador trabajador : trabajadores) {
            if (trabajador == null || trabajador.getApellido() == null) {
                continue;
            }
            if (trabajador.getApellido().toLowerCase().trim().equals(apellido.trim().toLowerCase())) {
                resultado.add(trabajador);
            }

        }
        return resultado;
    }

    //TODO eliminar trabajadores
    public boolean eliminarTrabajador(String dni) {

       Trabajador trabajador = buscarTrabajador(dni);
       if (trabajador == null) {
           return false;
       }
       boolean eliminado = trabajadores.remove(trabajador);
       if (eliminado) {
           guardarTrabajadores(trabajadores);
       }
       return eliminado;
    }

    //TODO modificar trabajadores
    public boolean modificarTrabajador(String dni, Trabajador trabajadorEditado) {

        Trabajador trabajador = buscarTrabajador(dni);
        if(trabajador == null || trabajadorEditado == null) {
            return false;
        }

        if (trabajadorEditado.getNombre() != null && !trabajadorEditado.getNombre().trim().isEmpty()) {
            trabajador.setNombre(trabajadorEditado.getNombre().trim());
        }
        if (trabajadorEditado.getApellido() != null && !trabajadorEditado.getApellido().trim().isEmpty()) {
            trabajador.setApellido(trabajadorEditado.getApellido().trim());
        }
        if (trabajadorEditado.getEmail() != null && !trabajadorEditado.getEmail().trim().isEmpty()) {
            trabajador.setEmail(trabajadorEditado.getEmail().trim());
        }
        if (trabajadorEditado.getSalario() > 0) {
            trabajador.setSalario(trabajadorEditado.getSalario());
        }
        if (trabajadorEditado.getExperiencia() >= 0) {
            trabajador.setExperiencia(trabajadorEditado.getExperiencia());
        }

        guardarTrabajadores(trabajadores);
        return true;
    }
}
