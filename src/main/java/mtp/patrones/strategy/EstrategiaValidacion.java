package mtp.patrones.strategy;

import mtp.modelo.FormularioReserva;

/**
 * STRATEGY - "Diferentes políticas de validación".
 * Cada tipo de servicio exige datos distintos antes de poder reservar.
 * Todas las políticas cumplen este mismo contrato, así el mediador
 * puede usar cualquiera sin saber cuál es.
 */
public interface EstrategiaValidacion {

    // Devuelve "" si los datos son correctos, o el motivo del error
    String validar(FormularioReserva datos);

    String getNombre();
}
