package traveling.eventos;

import java.util.HashMap;

import traveling.dominio.Reserva;

// Cuenta cuantas veces ocurre cada evento
public class SistemaEstadisticas implements ObservadorReserva {
    private HashMap<String, Integer> contador = new HashMap<>();   // evento -> veces

    @Override
    public void actualizar(Reserva reserva, String evento) {
        contador.put(evento, getContador(evento) + 1);
        System.out.println("   [Estadisticas] Registrado " + evento + " de " + reserva.getId());
    }

    public int getContador(String evento) {
        if (contador.get(evento) == null) {
            return 0;
        }
        return contador.get(evento);
    }

    public void mostrarResumen() {
        System.out.println("=== Estadisticas ===");
        for (String evento : contador.keySet()) {
            System.out.println("  " + evento + ": " + contador.get(evento));
        }
    }
}
