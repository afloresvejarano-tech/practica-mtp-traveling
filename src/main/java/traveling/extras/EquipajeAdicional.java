package traveling.extras;

import traveling.dominio.ServicioViaje;

public class EquipajeAdicional extends ExtraServicio {

    public EquipajeAdicional(ServicioViaje servicio) {
        super(servicio);
    }

    @Override
    public String getNombreExtra() {
        return "Equipaje adicional";
    }

    @Override
    public double getPrecioExtra() {
        return 40.0;
    }
}
