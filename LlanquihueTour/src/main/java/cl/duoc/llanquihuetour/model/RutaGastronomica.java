package cl.duoc.llanquihuetour.model;

public class RutaGastronomica extends ServicioTuristico {
    private String plato;

    public RutaGastronomica(String nombre, int precio, int horas, String plato) {
        super(nombre, precio, horas);
        this.plato = plato;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Ruta Gastronómica] " + getNombre() + " | $" + getPrecio() + " | " + getHoras() + " hrs | Plato: " + plato);
    }
}