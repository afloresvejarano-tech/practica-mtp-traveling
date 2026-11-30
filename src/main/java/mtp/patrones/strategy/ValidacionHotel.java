package mtp.patrones.strategy;

import mtp.modelo.FormularioReserva;

/** Hotel: fechas de entrada y salida y tipo de habitación obligatorios. */
public class ValidacionHotel extends ValidacionBase {

    @Override
    protected String validarEspecifico(FormularioReserva datos) {
        if (vacio(datos.getFechaInicio()) || vacio(datos.getFechaFin())) {
            return "Un hotel necesita fecha de entrada y de salida.";
        }
        if (vacio(datos.getPreferencias())) {
            return "Indica el tipo de habitación (doble, suite...).";
        }
        return "";
    }

    @Override
    public String getNombre() {
        return "Validación de hoteles";
    }
}
