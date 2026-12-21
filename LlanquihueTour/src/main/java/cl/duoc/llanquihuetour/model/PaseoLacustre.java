package cl.duoc.llanquihuetour.model;

public class PaseoLacustre extends ServicioTuristico {
    private String embarcacion;

    public PaseoLacustre(String nombre, int precio, int horas, String embarcacion) {
        super(nombre, precio, horas);
        this.embarcacion = embarcacion;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Paseo Lacustre] " + getNombre() + " | $" + getPrecio() + " | " + getHoras() + " hrs | Nave: " + embarcacion);
    }
}