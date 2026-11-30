package traveling.eventos;

import traveling.dominio.Reserva;

public interface ObservadorReserva {
    void actualizar(Reserva reserva, String evento);
}
