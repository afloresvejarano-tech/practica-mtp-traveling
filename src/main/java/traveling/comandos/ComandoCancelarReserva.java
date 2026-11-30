package traveling.comandos;

import traveling.plataforma.PlataformaTraveling;

public class ComandoCancelarReserva implements Comando {
    private PlataformaTraveling plataforma;
    private String idReserva;

    public ComandoCancelarReserva(PlataformaTraveling plataforma, String idReserva) {
        this.plataforma = plataforma;
        this.idReserva = idReserva;
    }

    @Override
    public void ejecutar() {
        plataforma.cancelarReserva(idReserva);
    }

    @Override
    public String getDescripcion() {
        return "Cancelar reserva " + idReserva;
    }
}
