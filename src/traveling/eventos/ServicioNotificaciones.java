package traveling.eventos;

import traveling.dominio.Reserva;

// Avisa al cliente de cada cambio (simulamos el email con un mensaje)
public class ServicioNotificaciones implements ObservadorReserva {

    @Override
    public void actualizar(Reserva reserva, String evento) {
        System.out.println("   [Notificacion] Email a " + reserva.getCliente().getEmail()
                + ": tu reserva " + reserva.getId() + " esta " + evento);
    }
}
