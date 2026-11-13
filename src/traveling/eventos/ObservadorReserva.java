package traveling.eventos;

import traveling.dominio.Reserva;

// Observer: lo implementa cualquier componente que quiera enterarse de los cambios de una reserva
public interface ObservadorReserva {
    void actualizar(Reserva reserva, String evento);
}
