package com.svalero.zoologico.gestion;

import com.svalero.zoologico.model.Usuario;

import java.util.ArrayList;

import static com.svalero.zoologico.util.FicheroUtils.*;

public class GestionUsuario {

    private ArrayList<Usuario> usuarios;

    public GestionUsuario(){
        usuarios = cargarUsuarios();
        if (usuarios == null){
            usuarios = new ArrayList<>();
        }
    }
    //TODO listar usuarios
    public ArrayList<Usuario> listarUsuarios(){
        return usuarios;
    }
    //TODO registrar usuarios
    public boolean registrarUsuario(Usuario usuario){

        if (usuario == null){
            return false;
        }
        if (usuario.getNombre() == null || usuario.getNombre().trim().isEmpty()){
            return false;
        }
        if (usuario.getApellido() == null || usuario.getApellido().trim().isEmpty()){
            return false;
        }
        if (usuario.getDni() == null || usuario.getDni().trim().isEmpty()){
            return false;
        }

        if (usuario.getFechaRegistro() == null){
            return false;
        }
        if (buscarUsuario(usuario.getDni().toLowerCase().trim()) != null){
            return false;
        }

        usuarios.add(usuario);
        guardarUsuarios(usuarios);
        return true;

    }
    //TODO buscar usuarios
    public Usuario buscarUsuario(String dni){
        if (dni == null || dni.trim().isEmpty()){
            return null;
        }
        for (Usuario usuario : usuarios){
            if (usuario == null || usuario.getDni() == null){
                continue;
            }
            if (usuario.getDni().toLowerCase().trim().equals(dni.toLowerCase().trim())){
                return usuario;
            }
        }
        return null;
    }

    public ArrayList<Usuario> buscarPorNombre(String nombre){

        ArrayList<Usuario> resultado = new ArrayList<>();

        if (nombre == null || nombre.trim().isEmpty()){
            return resultado;
        }
        for (Usuario usuario : usuarios){
            if (usuario == null || usuario.getNombre() == null) {
                continue;
            }
            if (usuario.getNombre().toLowerCase().trim().equals(nombre.toLowerCase().trim())){
                resultado.add(usuario);
            }
        }
        return resultado;
    }
    //TODO eliminar usuarios
    public boolean eliminarUsuario(String dni){

        Usuario usuario = buscarUsuario(dni);

        if (usuario == null){
            return false;
        }
        boolean eliminado = usuarios.remove(usuario);
        if (eliminado){
            guardarUsuarios(usuarios);
        }
        return eliminado;
    }

    //TODO modificar usuarios
    public boolean modificarUsuario(String dni, Usuario usuarioEditado){

        Usuario usuario = buscarUsuario(dni);
        if(usuario == null || usuarioEditado == null) {
            return false;
        }

        if (usuarioEditado.getNombre() != null && !usuarioEditado.getNombre().trim().isEmpty()) {
            usuario.setNombre(usuarioEditado.getNombre().trim());
        }
        if (usuarioEditado.getApellido() != null && !usuarioEditado.getApellido().trim().isEmpty()) {
            usuario.setApellido(usuarioEditado.getApellido().trim());
        }
        if (usuarioEditado.getTelefono() != null && !usuarioEditado.getTelefono().trim().isEmpty()) {
            usuario.setTelefono(usuarioEditado.getTelefono().trim());
        }
        if (usuarioEditado.getFechaRegistro() != null){
            usuario.setFechaRegistro(usuarioEditado.getFechaRegistro());
        }
        usuario.setBonoAnual(usuarioEditado.isBonoAnual());



        guardarUsuarios(usuarios);
        return true;
    }
}

