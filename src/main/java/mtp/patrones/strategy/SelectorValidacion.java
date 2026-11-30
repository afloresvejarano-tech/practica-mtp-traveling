package mtp.patrones.strategy;

public class SelectorValidacion {

    public static EstrategiaValidacion seleccionar(String tipo) {
        if (tipo.equals("VUELO")) {
            return new ValidacionVuelo();
        } else if (tipo.equals("HOTEL")) {
            return new ValidacionHotel();
        } else if (tipo.equals("COCHE")) {
            return new ValidacionCoche();
        } else {
            throw new IllegalArgumentException("Tipo de servicio no válido: " + tipo);
        }
    }
}
