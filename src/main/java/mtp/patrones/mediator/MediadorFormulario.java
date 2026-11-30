package mtp.patrones.mediator;

import mtp.modelo.FormularioReserva;

/**
 * MEDIATOR - "Coordinación entre elementos".
 * Los controles del formulario no se hablan entre ellos: avisan al mediador
 * de lo que ha pasado y el mediador decide qué tienen que hacer los demás.
 * (Mismo esquema que ChatMediator en el ejemplo del profesor.)
 */
public interface MediadorFormulario {
    void tipoCambiado(String tipo);
    void buscarPulsado(String tipo, String destino);
    void datosCambiados(FormularioReserva datos);
    void reservaRealizada(String idReserva);
}
