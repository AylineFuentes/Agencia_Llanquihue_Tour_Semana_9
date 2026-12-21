package cl.duoc.llanquihuetour.model;

public class Vehiculo extends RecursoAgencia {
    private String patente;
    private int capacidad;

    public Vehiculo(String patente, String modelo, int capacidad) {
        super(modelo);
        this.patente = patente;
        this.capacidad = capacidad;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Vehículo] " + getNombre() + " | Patente: " + patente + " | Capacidad: " + capacidad);
    }
}