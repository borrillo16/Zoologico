package com.svalero.zoologico.util;

import com.svalero.zoologico.model.Trabajador;

import java.io.*;
import java.util.ArrayList;

public class FicheroUtils {

    private static final String FICHERO_TRABAJADORES = "trabajadores.dat";

    //FIXME lanzar errores al usuario
    public static void guardarTrabajadores(ArrayList<Trabajador> trabajadores){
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
}
