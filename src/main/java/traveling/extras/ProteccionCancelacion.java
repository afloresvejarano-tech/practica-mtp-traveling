package traveling.extras;

import traveling.dominio.ServicioViaje;

public class ProteccionCancelacion extends ExtraServicio {

    public ProteccionCancelacion(ServicioViaje servicio) {
        super(servicio);
    }

    @Override
    public String getNombreExtra() {
        return "Proteccion de cancelacion";
    }

    @Override
    public double getPrecioExtra() {
        return 25.0;
    }
}
