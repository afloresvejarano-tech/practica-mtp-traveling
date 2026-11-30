package mtp.patrones.strategy;

import mtp.modelo.FormularioReserva;

/**
 * Comprobaciones comunes a todas las políticas (datos del cliente y servicio elegido).
 * Cada política concreta solo escribe sus reglas propias en validarEspecifico().
 * (La misma idea que EstadoBase en el núcleo: lo común en una clase abstracta.)
 */
public abstract class ValidacionBase implements EstrategiaValidacion {

    @Override
    public String validar(FormularioReserva datos) {
        if (vacio(datos.getNombre())) {
            return "Falta el nombre del cliente.";
        }
        if (vacio(datos.getEmail()) || !datos.getEmail().contains("@")) {
            return "Escribe un email válido.";
        }
        if (datos.getServicioElegido() < 0) {
            return "Busca un destino y elige un servicio de la lista.";
        }
        return validarEspecifico(datos);
    }

    protected abstract String validarEspecifico(FormularioReserva datos);

    protected boolean vacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
