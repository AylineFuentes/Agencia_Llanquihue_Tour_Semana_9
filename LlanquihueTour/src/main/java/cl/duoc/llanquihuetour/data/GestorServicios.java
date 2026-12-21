package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.utils.LectorArchivos;

import java.util.ArrayList;

public class GestorServicios {
    private ArrayList<ServicioTuristico> servicios = new ArrayList<>();

    public void agregar(ServicioTuristico s) {
        servicios.add(s);
    }

    public void mostrarTodo() {
        System.out.println("\n--- LISTA DE SERVICIOS ---");
        for (ServicioTuristico s : servicios) {
            s.mostrarDatos();
        }
    }

    public void buscarPorNombre(String texto) {
        System.out.println("\n--- RESULTADOS PARA: " + texto + " ---");
        boolean encontrado = false;

        for (ServicioTuristico s : servicios) {
            if (s.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                s.mostrarDatos();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron servicios.");
        }
    }

    public void cargarArchivo(String ruta) {
        ArrayList<String[]> filas = LectorArchivos.leerArchivo(ruta);

        for (String[] f : filas) {
            String tipo = f[0];
            String nombre = f[1];
            int precio = Integer.parseInt(f[2]);
            int horas = Integer.parseInt(f[3]);
            String extra = f[4];

            if (tipo.equals("PASEO")) {
                servicios.add(new PaseoLacustre(nombre, precio, horas, extra));
            } else if (tipo.equals("CULTURAL")) {
                servicios.add(new ExcursionCultural(nombre, precio, horas, extra));
            } else if (tipo.equals("GASTRONOMICA")) {
                servicios.add(new RutaGastronomica(nombre, precio, horas, extra));
            }
        }
    }
}