package traveling.creacion;

import traveling.dominio.CocheAlquiler;
import traveling.dominio.Hotel;
import traveling.dominio.ServicioBase;
import traveling.dominio.Vuelo;

// Factory Method: crea el servicio adecuado segun el tipo.
// Para un tipo nuevo solo hay que anadir otro "else if".
public class FabricaServicios {

    // detalle = aerolinea, nombre del hotel o modelo del coche
    public ServicioBase crearServicio(String tipo, String destino, String detalle, double precio) {
        if (tipo.equals("VUELO")) {
            return new Vuelo(destino, detalle, precio);
        } else if (tipo.equals("HOTEL")) {
            return new Hotel(destino, detalle, precio);
        } else if (tipo.equals("COCHE")) {
            return new CocheAlquiler(destino, detalle, precio);
        }
        return null;
    }
}
