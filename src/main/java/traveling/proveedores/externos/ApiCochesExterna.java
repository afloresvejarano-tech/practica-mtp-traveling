package traveling.proveedores.externos;

import java.util.HashMap;

// Simula la API de una empresa de alquiler de coches (no la podemos modificar)
public class ApiCochesExterna {
    private int contadorContratos = 0;

    // Devuelve modelo -> precio
    public HashMap<String, Double> consultarFlota(String ciudad) {
        HashMap<String, Double> flota = new HashMap<>();
        flota.put("Seat Ibiza", 90.0);
        flota.put("Toyota Corolla", 140.0);
        return flota;
    }

    public String alquilar(String modelo, String conductor) {
        contadorContratos++;
        System.out.println("   [API Coches] alquilar(" + modelo + ", " + conductor + ")");
        return "CTR-" + contadorContratos;
    }

    public void anularContrato(String numeroContrato) {
        System.out.println("   [API Coches] anularContrato(" + numeroContrato + ")");
    }
}
