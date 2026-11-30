package traveling.comandos;

import traveling.dominio.Reserva;
import traveling.plataforma.PlataformaTraveling;

public class ComandoCrearReserva implements Comando {
    private PlataformaTraveling plataforma;
    private Reserva reserva;

    public ComandoCrearReserva(PlataformaTraveling plataforma, Reserva reserva) {
        this.plataforma = plataforma;
        this.reserva = reserva;
    }

    @Override
    public void ejecutar() {
        plataforma.registrarReserva(reserva);
    }

    @Override
    public String getDescripcion() {
        return "Crear reserva " + reserva.getId();
    }
}
