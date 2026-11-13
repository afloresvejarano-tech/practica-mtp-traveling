package traveling.estados;

import traveling.dominio.Reserva;

public class EstadoPendientePago extends EstadoBase {

    @Override
    public String getNombre() {
        return "PENDIENTE_PAGO";
    }

    @Override
    public boolean pagar(Reserva reserva) {
        reserva.setEstado(new EstadoConfirmada());
        return true;
    }

    @Override
    public boolean cancelar(Reserva reserva) {
        reserva.setEstado(new EstadoCancelada());
        return true;
    }
}
