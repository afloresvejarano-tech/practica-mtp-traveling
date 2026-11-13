package traveling.plataforma;

import java.util.HashMap;

import traveling.dominio.Reserva;

// Singleton: un unico almacen con todas las reservas de la plataforma
public class GestorReservas {
    private static GestorReservas instancia;

    private HashMap<String, Reserva> reservas = new HashMap<>();   // id -> reserva

    private GestorReservas() {
    }

    public static GestorReservas getInstancia() {
        if (instancia == null) {
            instancia = new GestorReservas();
        }
        return instancia;
    }

    public void guardar(Reserva reserva) {
        reservas.put(reserva.getId(), reserva);
    }

    public Reserva buscar(String id) {
        return reservas.get(id);
    }
}
