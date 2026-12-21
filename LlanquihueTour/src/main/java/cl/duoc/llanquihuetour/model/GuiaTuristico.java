package cl.duoc.llanquihuetour.model;

public class GuiaTuristico extends RecursoAgencia {
    private Rut rut;
    private Direccion direccion;
    private String idioma;

    public GuiaTuristico(Rut rut, String nombre, Direccion direccion, String idioma) {
        super(nombre);
        this.rut = rut;
        this.direccion = direccion;
        this.idioma = idioma;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Guía] " + getNombre() + " | RUT: " + rut + " | Dir: " + direccion + " | Idioma: " + idioma);
    }
}