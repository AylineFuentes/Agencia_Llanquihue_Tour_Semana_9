package cl.duoc.llanquihuetour.model;

import cl.duoc.llanquihuetour.utils.RutInvalidoExcepcion;

public class Rut {
    private String numero;

    public Rut(String numero) throws RutInvalidoExcepcion {
        if (numero == null || !numero.contains("-") || numero.length() < 9) {
            throw new RutInvalidoExcepcion("RUT inválido. Debe tener guion y al menos 9 caracteres (ej: 12345678-9).");
        }
        this.numero = numero;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public String toString() {
        return numero;
    }
}