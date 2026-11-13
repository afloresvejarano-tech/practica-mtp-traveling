package traveling.proveedores.externos;

// Simula la API de una aerolinea externa (no la podemos modificar)
public class ApiAerolineaExterna {
    private int contadorReservas = 0;

    public String[] searchFlights(String destinationCity) {
        String[] vuelos = { "SK101", "SK202" };
        return vuelos;
    }

    public double getFlightPrice(String flightCode) {
        if (flightCode.equals("SK101")) {
            return 120.0;
        }
        return 95.0;
    }

    public String bookFlight(String flightCode, String passengerName) {
        contadorReservas++;
        System.out.println("   [API Aerolinea] bookFlight(" + flightCode + ", " + passengerName + ")");
        return "PNR" + contadorReservas;
    }

    public void cancelBooking(String pnr) {
        System.out.println("   [API Aerolinea] cancelBooking(" + pnr + ")");
    }
}
