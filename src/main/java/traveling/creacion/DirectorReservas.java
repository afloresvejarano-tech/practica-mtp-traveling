package traveling.creacion;

import traveling.dominio.Cliente;
import traveling.dominio.ServicioViaje;

public class DirectorReservas {
    private ReservaBuilder builder;

    public DirectorReservas(ReservaBuilder builder) {
        this.builder = builder;
    }

    public void setBuilder(ReservaBuilder builder) {
        this.builder = builder;
    }

    public void construirReservaBasica(Cliente cliente, ServicioViaje servicio) {
        builder.crearReserva();
        builder.ponerCliente(cliente);
        builder.ponerServicio(servicio);
        builder.ponerSeguro("Sin seguro");
        builder.ponerPago("Pendiente");
    }

    public void construirReservaPremium(Cliente cliente, ServicioViaje servicio) {
        builder.crearReserva();
        builder.ponerCliente(cliente);
        builder.ponerServicio(servicio);
        builder.ponerPreferencias("la mejor disponible");
        builder.ponerSolicitudesEspeciales("Atencion prioritaria");
        builder.ponerSeguro("Seguro a todo riesgo");
        builder.ponerPago("Pendiente");
    }
}
