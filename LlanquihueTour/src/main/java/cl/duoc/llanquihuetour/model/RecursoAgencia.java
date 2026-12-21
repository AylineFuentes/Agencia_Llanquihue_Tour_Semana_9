package cl.duoc.llanquihuetour.model;

public abstract class RecursoAgencia implements Registrable {
    private String nombre;

    public RecursoAgencia(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() {
        return nombre;
    }
}