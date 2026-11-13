package traveling.extras;

import traveling.dominio.ServicioViaje;

public class SeguroViaje extends ExtraServicio {

    public SeguroViaje(ServicioViaje servicio) {
        super(servicio);
    }

    @Override
    public String getNombreExtra() {
        return "Seguro de viaje";
    }

    @Override
    public double getPrecioExtra() {
        return 30.0;
    }
}
