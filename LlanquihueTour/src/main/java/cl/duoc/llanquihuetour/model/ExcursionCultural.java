package cl.duoc.llanquihuetour.model;

public class ExcursionCultural extends ServicioTuristico {
    private String lugar;

    public ExcursionCultural(String nombre, int precio, int horas, String lugar) {
        super(nombre, precio, horas);
        this.lugar = lugar;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Excursión Cultural] " + getNombre() + " | $" + getPrecio() + " | " + getHoras() + " hrs | Lugar: " + lugar);
    }
}
