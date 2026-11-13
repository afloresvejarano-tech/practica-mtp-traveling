package traveling.extras;

import traveling.dominio.ServicioViaje;

public class ServicioPrioritario extends ExtraServicio {

    public ServicioPrioritario(ServicioViaje servicio) {
        super(servicio);
    }

    @Override
    public String getNombreExtra() {
        return "Servicio prioritario";
    }

    @Override
    public double getPrecioExtra() {
        return 15.0;
    }
}
