package traveling.creacion;

import traveling.dominio.Cliente;
import traveling.dominio.Reserva;
import traveling.dominio.ServicioViaje;

// Builder: pasos para construir una reserva sin un constructor con muchos parametros
public interface ReservaBuilder {
    void crearReserva();
    void ponerCliente(Cliente cliente);
    void ponerServicio(ServicioViaje servicio);
    void ponerFechas(String fechaInicio, String fechaFin);
    void ponerDestino(String destino);
    void ponerPreferencias(String preferencias);
    void ponerEquipaje(String equipaje);
    void ponerSolicitudesEspeciales(String solicitudes);
    void ponerSeguro(String seguro);
    void ponerPago(String informacionPago);
    Reserva obtenerReserva();
}
