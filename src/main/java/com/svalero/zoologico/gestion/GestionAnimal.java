package com.svalero.zoologico.gestion;

import com.svalero.zoologico.model.Animal;

import java.util.ArrayList;

import static com.svalero.zoologico.util.FicheroUtils.cargarAnimales;
import static com.svalero.zoologico.util.FicheroUtils.guardarAnimales;

public class GestionAnimal {

    private ArrayList<Animal> animales;

    public  GestionAnimal() {
        animales = cargarAnimales();
        if (animales == null) {
            animales = new ArrayList<>();
        }
    }

    //TODO registrar animales
    public boolean registrarAnimal(Animal animal) {
        if (animal == null) {
            return false;
        }
        if (animal.getNombreCientifico() == null || animal.getNombreCientifico().trim().isEmpty()) {
            return false;
        }
        if (animal.getEspecie() == null || animal.getEspecie().trim().isEmpty()) {
            return false;
        }
        if (animal.getSexo() == null || animal.getSexo().trim().isEmpty()) {
            return false;
        }
        if (animal.getCodigo() == null || animal.getCodigo().trim().isEmpty()) {
            return false;
        }
        if (animal.getFechaNacimiento() == null) {
            return false;
        }
        if (buscarAnimal(animal.getCodigo().trim()) != null) {
            return false;
        }
        animales.add(animal);
        guardarAnimales(animales);
        return true;
    }

    //TODO listar animales
    public ArrayList<Animal> listarAnimal() {
        return animales;
    }

    //TODO buscar animale por codigo
    public Animal buscarAnimal(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            return null;
        }
        for (Animal animal : animales) {
            if (animal == null || animal.getCodigo() == null) {
                continue;
            }
            if (animal.getCodigo().trim().equals(codigo.trim().toLowerCase())) {
                return animal;
            }
        }
        return null;
    }
    //TODO buscr animales por nombre cientifico
    public ArrayList<Animal> buscarPorNombreCientifico(String nombreCientifico) {

        ArrayList<Animal> resultado = new ArrayList<>();

        if (nombreCientifico == null || nombreCientifico.trim().isEmpty()) {
            return resultado;
        }
        for (Animal animal : animales) {
            if (animal == null || animal.getNombreCientifico() == null) {
                continue;
            }
            if (animal.getNombreCientifico().trim().equals(nombreCientifico.trim())) {
                resultado.add(animal);
            }

        }
        return resultado;
    }
    //TODO eliminar animales
    public boolean eliminarAnimal(String codigo) {

        Animal animal = buscarAnimal(codigo);

        if (animal  == null) {
            return false;
        }
        boolean eliminado = animales.remove(animal);
        if (eliminado) {
            guardarAnimales(animales);
        }
        return eliminado;
    }

    //TODO modificar animales
    public boolean modificarAnimal(String codigo, Animal animalEditado) {

        Animal animal = buscarAnimal(codigo);

        if (animal == null || animalEditado == null) {
            return false;
        }
        if (animalEditado.getNombreCientifico() != null && !animalEditado.getNombreCientifico().trim().isEmpty()) {
            animal.setNombreCientifico(animalEditado.getNombreCientifico().trim().toLowerCase());
        }
        if (animalEditado.getEspecie() != null && !animalEditado.getEspecie().trim().isEmpty()) {
            animal.setEspecie(animalEditado.getEspecie().trim().toLowerCase());
        }
        if (animalEditado.getSexo() != null && !animalEditado.getSexo().trim().isEmpty()) {
            animal.setSexo(animalEditado.getSexo().trim().toLowerCase());
        }
        if (animalEditado.getFechaNacimiento() != null) {
            animal.setFechaNacimiento(animalEditado.getFechaNacimiento());
        }

        guardarAnimales(animales);
        return true;
    }

}
