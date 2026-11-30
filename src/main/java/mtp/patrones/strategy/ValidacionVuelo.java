package mtp.patrones.strategy;

import mtp.modelo.FormularioReserva;

public class ValidacionVuelo extends ValidacionBase {

    @Override
    protected String validarEspecifico(FormularioReserva datos) {
        if (vacio(datos.getFechaInicio())) {
            return "Indica la fecha de ida del vuelo.";
        }
        return "";
    }

    @Override
    public String getNombre() {
        return "Validación de vuelos";
    }
}
