package traveling.creacion;

import traveling.dominio.Cliente;
import traveling.dominio.Reserva;
import traveling.dominio.ServicioViaje;

// Pasos comunes a todos los builders, para no repetirlos en cada uno
public abstract class BuilderReservaBase implements ReservaBuilder {
    protected Reserva reserva;

    protected abstract String getTipo();

    @Override
    public void crearReserva() {
        reserva = new Reserva(getTipo());
    }

    @Override
    public void ponerCliente(Cliente cliente) {
        reserva.setCliente(cliente);
    }

    @Override
    public void ponerServicio(ServicioViaje servicio) {
        reserva.setServicio(servicio);
    }

    @Override
    public void ponerFechas(String fechaInicio, String fechaFin) {
        reserva.setFechaInicio(fechaInicio);
        reserva.setFechaFin(fechaFin);
    }

    @Override
    public void ponerDestino(String destino) {
        reserva.setDestino(destino);
    }

    @Override
    public void ponerPreferencias(String preferencias) {
        reserva.setPreferencias(preferencias);
    }

    @Override
    public void ponerEquipaje(String equipaje) {
        reserva.setEquipaje(equipaje);
    }

    @Override
    public void ponerSolicitudesEspeciales(String solicitudes) {
        reserva.setSolicitudesEspeciales(solicitudes);
    }

    @Override
    public void ponerSeguro(String seguro) {
        reserva.setSeguro(seguro);
    }

    @Override
    public void ponerPago(String informacionPago) {
        reserva.setInformacionPago(informacionPago);
    }

    @Override
    public Reserva obtenerReserva() {
        return reserva;
    }
}
