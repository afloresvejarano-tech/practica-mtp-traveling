package mtp.patrones.strategy;

import mtp.modelo.FormularioReserva;

public class ValidacionCoche extends ValidacionBase {

    @Override
    protected String validarEspecifico(FormularioReserva datos) {
        if (vacio(datos.getFechaInicio()) || vacio(datos.getFechaFin())) {
            return "Un coche necesita fecha de recogida y de devolución.";
        }
        if (vacio(datos.getDni())) {
            return "El conductor debe indicar su DNI.";
        }
        return "";
    }

    @Override
    public String getNombre() {
        return "Validación de coches";
    }
}
