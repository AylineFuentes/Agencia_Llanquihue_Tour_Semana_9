package cl.duoc.llanquihuetour.data;

import cl.duoc.llanquihuetour.model.*;
import cl.duoc.llanquihuetour.utils.LectorArchivos;
import cl.duoc.llanquihuetour.utils.RutInvalidoExcepcion;

import java.util.ArrayList;

public class GestorEntidades {
    private ArrayList<Registrable> lista = new ArrayList<>();

    public void agregar(Registrable r) {
        lista.add(r);
    }

    public void mostrarTodo() {
        System.out.println("\n--- LISTA DE ENTIDADES ---");
        for (Registrable r : lista) {
            r.mostrarDatos();
        }
    }

    public void contarPorTipo() {
        int guias = 0;
        int colaboradores = 0;
        int vehiculos = 0;

        for (Registrable r : lista) {
            if (r instanceof GuiaTuristico) {
                guias++;
            } else if (r instanceof ColaboradorExterno) {
                colaboradores++;
            } else if (r instanceof Vehiculo) {
                vehiculos++;
            }
        }

        System.out.println("\n--- RESUMEN ---");
        System.out.println("Guías: " + guias);
        System.out.println("Colaboradores: " + colaboradores);
        System.out.println("Vehículos: " + vehiculos);
    }

    public void cargarArchivo(String ruta) {
        ArrayList<String[]> filas = LectorArchivos.leerArchivo(ruta);

        for (String[] f : filas) {
            try {
                if (f[0].equals("GUIA")) {
                    lista.add(new GuiaTuristico(new Rut(f[1]), f[2], new Direccion(f[3], f[4]), f[5]));
                } else if (f[0].equals("COLABORADOR")) {
                    lista.add(new ColaboradorExterno(new Rut(f[1]), f[2], new Direccion(f[3], f[4]), f[5]));
                } else if (f[0].equals("VEHICULO")) {
                    lista.add(new Vehiculo(f[1], f[2], Integer.parseInt(f[3])));
                }
            } catch (RutInvalidoExcepcion e) {
                System.out.println("Error de RUT en archivo: " + e.getMessage());
            }
        }
    }
}