package traveling.estados;

import traveling.dominio.Reserva;

// State: cada estado decide que operaciones se permiten y a que estado se pasa.
//
// CREADA -confirmar-> PENDIENTE_PAGO -pagar-> CONFIRMADA -completar-> COMPLETADA
// Desde CREADA, PENDIENTE_PAGO y CONFIRMADA se puede cancelar -> CANCELADA
public interface EstadoReserva {
    String getNombre();
    boolean confirmar(Reserva reserva);
    boolean pagar(Reserva reserva);
    boolean completar(Reserva reserva);
    boolean cancelar(Reserva reserva);
}
