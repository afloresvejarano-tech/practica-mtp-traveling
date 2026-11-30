package traveling.estados;

import traveling.dominio.Reserva;

public interface EstadoReserva {
    String getNombre();
    boolean confirmar(Reserva reserva);
    boolean pagar(Reserva reserva);
    boolean completar(Reserva reserva);
    boolean cancelar(Reserva reserva);
}
