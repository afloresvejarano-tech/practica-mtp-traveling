package traveling.comandos;

import traveling.plataforma.PlataformaTraveling;

public class ComandoCompletarReserva implements Comando {
    private PlataformaTraveling plataforma;
    private String idReserva;

    public ComandoCompletarReserva(PlataformaTraveling plataforma, String idReserva) {
        this.plataforma = plataforma;
        this.idReserva = idReserva;
    }

    @Override
    public void ejecutar() {
        plataforma.completarReserva(idReserva);
    }

    @Override
    public String getDescripcion() {
        return "Completar reserva " + idReserva;
    }
}
