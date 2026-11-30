package mtp.patrones.strategy;

import mtp.modelo.FormularioReserva;

public interface EstrategiaValidacion {

    String validar(FormularioReserva datos);

    String getNombre();
}
