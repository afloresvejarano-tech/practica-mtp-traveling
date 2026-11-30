package mtp.patrones.strategy;

/**
 * Elige la política de validación según el tipo de servicio
 * (igual que SelectorDeBuilders en el núcleo).
 * Para un tipo nuevo solo hay que crear su clase y añadir otro "else if".
 */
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
