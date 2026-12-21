package cl.duoc.llanquihuetour.model;

public class ColaboradorExterno extends RecursoAgencia {
    private Rut rut;
    private Direccion direccion;
    private String rubro;

    public ColaboradorExterno(Rut rut, String nombre, Direccion direccion, String rubro) {
        super(nombre);
        this.rut = rut;
        this.direccion = direccion;
        this.rubro = rubro;
    }

    @Override
    public void mostrarDatos() {
        System.out.println("[Colaborador] " + getNombre() + " | RUT: " + rut + " | Dir: " + direccion + " | Rubro: " + rubro);
    }
}