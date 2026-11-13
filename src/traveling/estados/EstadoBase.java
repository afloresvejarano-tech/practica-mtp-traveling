package traveling.estados;

import traveling.dominio.Reserva;

// Por defecto ninguna operacion esta permitida.
// Cada estado sobrescribe solo las que si permite.
public abstract class EstadoBase implements EstadoReserva {

    protected boolean noPermitido(String operacion, Reserva reserva) {
        System.out.println("   [Error] No se puede " + operacion + " la reserva " + reserva.getId()
                + " porque esta " + getNombre());
        return false;
    }

    @Override
    public boolean confirmar(Reserva reserva) {
        return noPermitido("confirmar", reserva);
    }

    @Override
    public boolean pagar(Reserva reserva) {
        return noPermitido("pagar", reserva);
    }

    @Override
    public boolean completar(Reserva reserva) {
        return noPermitido("completar", reserva);
    }

    @Override
    public boolean cancelar(Reserva reserva) {
        return noPermitido("cancelar", reserva);
    }
}
