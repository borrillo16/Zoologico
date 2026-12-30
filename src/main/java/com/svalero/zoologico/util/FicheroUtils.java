package com.svalero.zoologico.util;

import com.svalero.zoologico.model.Animal;
import com.svalero.zoologico.model.Trabajador;
import com.svalero.zoologico.model.Usuario;

import java.io.*;
import java.util.ArrayList;

public class FicheroUtils {

    private static final String FICHERO_TRABAJADORES = "trabajadores.dat";
    private static final String FICHERO_USUARIOS = "usuarios.dat";
    private static final String FICHERO_ANIMALES = "animales.dat";

    //FIXME refactorizar métodos de guardar y cargar a genéricos
    //FIXME lanzar errores al usuario
    public static void guardarTrabajadores(ArrayList<Trabajador> trabajadores) {
        ObjectOutputStream serializador;
        try {

            serializador = new ObjectOutputStream(new FileOutputStream(FICHERO_TRABAJADORES));
            serializador.writeObject(trabajadores);
            serializador.close();
        } catch (FileNotFoundException fnfe) {
            System.out.println("FileNotFoundException");
            fnfe.printStackTrace();
        } catch (IOException ioe) {
            System.out.println("IOException");
            ioe.printStackTrace();
        }

    }

    public static ArrayList<Trabajador> cargarTrabajadores() {
        ObjectInputStream deserializador;

        try {
            deserializador = new ObjectInputStream(new FileInputStream(FICHERO_TRABAJADORES));
            return (ArrayList<Trabajador>) deserializador.readObject();

        } catch (FileNotFoundException fnfe) {
            System.out.println("FileNotFoundException");
            fnfe.printStackTrace();
        } catch (IOException ioe) {
            System.out.println("IOException");
            ioe.printStackTrace();
        } catch (ClassNotFoundException cnfe) {
            System.out.println("ClassNotFoundException");
            cnfe.printStackTrace();
        }
        return null;
    }

    public static void guardarUsuarios(ArrayList<Usuario> usuarios) {
        ObjectOutputStream serializador;
        try {
            serializador = new ObjectOutputStream(new FileOutputStream(FICHERO_USUARIOS));
            serializador.writeObject(usuarios);
            serializador.close();
        } catch (FileNotFoundException fnfe) {
            System.out.println("FileNotFoundException");
            fnfe.printStackTrace();
        } catch (IOException ioe) {
            System.out.println("IOException");
            ioe.printStackTrace();
        }
    }

    public static ArrayList<Usuario> cargarUsuarios() {
        ObjectInputStream deserializador;

        try {
            deserializador = new ObjectInputStream(new FileInputStream(FICHERO_USUARIOS));
            return (ArrayList<Usuario>) deserializador.readObject();
        } catch (FileNotFoundException fnfe) {
            System.out.println("FileNotFoundException");
            fnfe.printStackTrace();
        } catch (ClassNotFoundException cnfe) {
            System.out.println("ClassNotFoundException");
            cnfe.printStackTrace();
        } catch (IOException ioe) {
            System.out.println("IOException");
            ioe.printStackTrace();
        }
        return null;
    }


    public static void guardarAnimales(ArrayList<Animal> animales) {
        ObjectOutputStream serializador;

        try {
            serializador = new ObjectOutputStream(new FileOutputStream(FICHERO_ANIMALES));
            serializador.writeObject(animales);
            serializador.close();
        } catch (IOException ioe) {
            System.out.println("IOException");
            ioe.printStackTrace();
        }
    }

    public static ArrayList<Animal> cargarAnimales() {
        ObjectInputStream deserializador;

        try {
            deserializador = new ObjectInputStream(new FileInputStream(FICHERO_ANIMALES));
            return (ArrayList<Animal>) deserializador.readObject();
        } catch (ClassNotFoundException cnfe)  {
            System.out.println("ClassNotFoundException");
            cnfe.printStackTrace();
        } catch (IOException ioe) {
            System.out.println("IOException");
            ioe.printStackTrace();
        }
        return null;
    }
}