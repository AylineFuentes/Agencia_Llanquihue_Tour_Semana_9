package cl.duoc.llanquihuetour.utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LectorArchivos {

    public static ArrayList<String[]> leerArchivo(String ruta) {
        ArrayList<String[]> lista = new ArrayList<>();

        try {
            BufferedReader lector = new BufferedReader(new FileReader(ruta));
            String linea;

            while ((linea = lector.readLine()) != null) {
                if (!linea.isEmpty()) {
                    String[] datos = linea.split(";");
                    lista.add(datos);
                }
            }
            lector.close();
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + ruta);
        }

        return lista;
    }
}