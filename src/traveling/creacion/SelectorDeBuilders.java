package traveling.creacion;

// Elige el builder adecuado segun el tipo de reserva
public class SelectorDeBuilders {

    public static ReservaBuilder seleccionar(String tipo) {
        if (tipo.equals("VUELO")) {
            return new BuilderReservaVuelo();
        } else if (tipo.equals("HOTEL")) {
            return new BuilderReservaHotel();
        } else if (tipo.equals("COCHE")) {
            return new BuilderReservaCoche();
        } else if (tipo.equals("PAQUETE")) {
            return new BuilderReservaPaquete();
        } else {
            throw new IllegalArgumentException("Tipo de reserva no valido: " + tipo);
        }
    }
}
