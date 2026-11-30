package mtp.patrones.mediator;

import mtp.modelo.FormularioReserva;

public interface MediadorFormulario {
    void tipoCambiado(String tipo);
    void buscarPulsado(String tipo, String destino);
    void datosCambiados(FormularioReserva datos);
    void reservaRealizada(String idReserva);
}
