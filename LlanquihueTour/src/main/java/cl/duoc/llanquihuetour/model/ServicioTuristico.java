package cl.duoc.llanquihuetour.model;

public abstract class ServicioTuristico implements Registrable {
    private String nombre;
    private int precio;
    private int horas;

    public ServicioTuristico(String nombre, int precio, int horas) {
        this.nombre = nombre;
        this.precio = precio;
        this.horas = horas;
    }

    public String getNombre() { return nombre; }
    public int getPrecio() { return precio; }
    public int getHoras() { return horas; }
}