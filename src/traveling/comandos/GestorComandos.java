package traveling.comandos;

import java.util.ArrayList;
import java.util.List;

// Ejecuta comandos al momento o los guarda en una cola para ejecutarlos despues.
// Apunta en un historial todo lo que se ha ejecutado.
public class GestorComandos {
    private List<Comando> cola = new ArrayList<>();
    private List<String> historial = new ArrayList<>();

    public void ejecutar(Comando comando) {
        System.out.println(">> " + comando.getDescripcion());
        comando.ejecutar();
        historial.add(comando.getDescripcion());
    }

    public void encolar(Comando comando) {
        cola.add(comando);
    }

    public void ejecutarPendientes() {
        for (Comando comando : cola) {
            ejecutar(comando);
        }
        cola.clear();
    }

    public int getNumeroPendientes() {
        return cola.size();
    }

    public List<String> getHistorial() {
        return historial;
    }

    public void mostrarHistorial() {
        System.out.println("=== Historial ===");
        for (String operacion : historial) {
            System.out.println("  " + operacion);
        }
    }
}
