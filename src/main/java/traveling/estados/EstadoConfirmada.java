package traveling.estados;

import traveling.dominio.Reserva;

public class EstadoConfirmada extends EstadoBase {

    @Override
    public String getNombre() {
        return "CONFIRMADA";
    }

    @Override
    public boolean completar(Reserva reserva) {
        reserva.setEstado(new EstadoCompletada());
        return true;
    }

    @Override
    public boolean cancelar(Reserva reserva) {
        reserva.setEstado(new EstadoCancelada());
        return true;
    }
}
