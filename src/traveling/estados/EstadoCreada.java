package traveling.estados;

import traveling.dominio.Reserva;

public class EstadoCreada extends EstadoBase {

    @Override
    public String getNombre() {
        return "CREADA";
    }

    @Override
    public boolean confirmar(Reserva reserva) {
        reserva.setEstado(new EstadoPendientePago());
        return true;
    }

    @Override
    public boolean cancelar(Reserva reserva) {
        reserva.setEstado(new EstadoCancelada());
        return true;
    }
}
