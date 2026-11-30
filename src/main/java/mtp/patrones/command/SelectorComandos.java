package mtp.patrones.command;

import traveling.comandos.Comando;
import traveling.comandos.ComandoCancelarReserva;
import traveling.comandos.ComandoCompletarReserva;
import traveling.comandos.ComandoConfirmarReserva;
import traveling.comandos.ComandoPagarReserva;
import traveling.plataforma.PlataformaTraveling;

/**
 * COMMAND - cada botón de la pantalla se convierte en un objeto Comando.
 * Reutilizamos SIN CAMBIOS los comandos de la fase de patrones (traveling.comandos):
 * esta clase solo elige cuál crear según el botón pulsado.
 * El botón no sabe cómo se confirma o cancela una reserva: solo pide un comando.
 */
public class SelectorComandos {

    public static Comando crear(String operacion, PlataformaTraveling plataforma, String idReserva) {
        if (operacion.equals("CONFIRMAR")) {
            return new ComandoConfirmarReserva(plataforma, idReserva);
        } else if (operacion.equals("PAGAR")) {
            return new ComandoPagarReserva(plataforma, idReserva);
        } else if (operacion.equals("COMPLETAR")) {
            return new ComandoCompletarReserva(plataforma, idReserva);
        } else if (operacion.equals("CANCELAR")) {
            return new ComandoCancelarReserva(plataforma, idReserva);
        } else {
            throw new IllegalArgumentException("Operación no válida: " + operacion);
        }
    }
}
