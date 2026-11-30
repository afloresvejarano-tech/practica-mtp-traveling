package traveling.eventos;

import java.util.HashMap;

import traveling.dominio.Cliente;
import traveling.dominio.Reserva;

public class SistemaFidelizacion implements ObservadorReserva {
    private HashMap<String, Integer> puntos = new HashMap<>();

    @Override
    public void actualizar(Reserva reserva, String evento) {
        if (evento.equals("CONFIRMADA")) {
            Cliente cliente = reserva.getCliente();
            int ganados = (int) (reserva.getPrecioFinal() / 10);
            int total = getPuntos(cliente) + ganados;
            puntos.put(cliente.getDni(), total);
            System.out.println("   [Fidelizacion] " + cliente.getNombre() + " gana " + ganados
                    + " puntos (total: " + total + ")");
        }
    }

    public int getPuntos(Cliente cliente) {
        if (puntos.get(cliente.getDni()) == null) {
            return 0;
        }
        return puntos.get(cliente.getDni());
    }
}
