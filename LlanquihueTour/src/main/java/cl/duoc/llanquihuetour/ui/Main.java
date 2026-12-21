package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorEntidades;
import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.model.Direccion;
import cl.duoc.llanquihuetour.model.GuiaTuristico;
import cl.duoc.llanquihuetour.model.Rut;
import cl.duoc.llanquihuetour.utils.RutInvalidoExcepcion;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        GestorEntidades gestorEntidades = new GestorEntidades();
        GestorServicios gestorServicios = new GestorServicios();

        // Cargamos los datos desde los archivos .txt
        gestorEntidades.cargarArchivo("src/main/resources/entidades.txt");
        gestorServicios.cargarArchivo("src/main/resources/servicios.txt");

        int opcion = 0;

        while (opcion != 6) {
            System.out.println("\n=== LLANQUIHUE TOUR ===");
            System.out.println("1. Ver entidades");
            System.out.println("2. Ver servicios");
            System.out.println("3. Agregar guía turístico");
            System.out.println("4. Buscar servicio por nombre");
            System.out.println("5. Ver resumen por tipo");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            String entrada = sc.nextLine();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("OPCIÓN NO VÁLIDA. DEBE SER UN NÚMERO DEL 1 AL 6. VUELVE A ELEGIR.");
                continue;
            }

            if (opcion == 1) {
                gestorEntidades.mostrarTodo();
            } else if (opcion == 2) {
                gestorServicios.mostrarTodo();
            } else if (opcion == 3) {
                try {
                    System.out.print("RUT (ej: 12345678-9): ");
                    Rut rut = new Rut(sc.nextLine());
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Calle: ");
                    String calle = sc.nextLine();
                    System.out.print("Ciudad: ");
                    String ciudad = sc.nextLine();
                    System.out.print("Idioma: ");
                    String idioma = sc.nextLine();

                    GuiaTuristico guia = new GuiaTuristico(rut, nombre, new Direccion(calle, ciudad), idioma);
                    gestorEntidades.agregar(guia);
                    System.out.println("Guía agregado con éxito.");
                } catch (RutInvalidoExcepcion e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } else if (opcion == 4) {
                System.out.print("Escribe una palabra para buscar: ");
                String palabra = sc.nextLine();
                gestorServicios.buscarPorNombre(palabra);
            } else if (opcion == 5) {
                gestorEntidades.contarPorTipo();
            } else if (opcion == 6) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("OPCIÓN NO VÁLIDA. DEBE SER UN NÚMERO DEL 1 AL 6. VUELVE A ELEGIR.");
            }
        }

        sc.close();
    }
}