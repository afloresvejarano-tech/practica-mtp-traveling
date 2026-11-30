package traveling.comandos;

import traveling.plataforma.PlataformaTraveling;

public class ComandoPagarReserva implements Comando {
    private PlataformaTraveling plataforma;
    private String idReserva;

    public ComandoPagarReserva(PlataformaTraveling plataforma, String idReserva) {
        this.plataforma = plataforma;
        this.idReserva = idReserva;
    }

    @Override
    public void ejecutar() {
        plataforma.pagarReserva(idReserva);
    }

    @Override
    public String getDescripcion() {
        return "Pagar reserva " + idReserva;
    }
}
