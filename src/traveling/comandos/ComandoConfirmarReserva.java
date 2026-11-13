package traveling.comandos;

import traveling.plataforma.PlataformaTraveling;

public class ComandoConfirmarReserva implements Comando {
    private PlataformaTraveling plataforma;
    private String idReserva;

    public ComandoConfirmarReserva(PlataformaTraveling plataforma, String idReserva) {
        this.plataforma = plataforma;
        this.idReserva = idReserva;
    }

    @Override
    public void ejecutar() {
        plataforma.confirmarReserva(idReserva);
    }

    @Override
    public String getDescripcion() {
        return "Confirmar reserva " + idReserva;
    }
}
