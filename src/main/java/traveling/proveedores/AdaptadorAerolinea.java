package traveling.proveedores;

import java.util.ArrayList;
import java.util.List;

import traveling.creacion.FabricaServicios;
import traveling.dominio.Cliente;
import traveling.dominio.ServicioBase;
import traveling.dominio.ServicioViaje;
import traveling.proveedores.externos.ApiAerolineaExterna;

// Adapter: traduce nuestra interfaz a la API de la aerolinea
public class AdaptadorAerolinea implements ProveedorServicios {
    private ApiAerolineaExterna api;
    private FabricaServicios fabrica = new FabricaServicios();

    public AdaptadorAerolinea(ApiAerolineaExterna api) {
        this.api = api;
    }

    @Override
    public List<ServicioViaje> buscar(String destino) {
        List<ServicioViaje> resultado = new ArrayList<>();
        String[] codigos = api.searchFlights(destino);
        for (String codigo : codigos) {
            double precio = api.getFlightPrice(codigo);
            ServicioBase vuelo = fabrica.crearServicio("VUELO", destino, "SkyLine " + codigo, precio);
            vuelo.setProveedor(this, codigo);
            resultado.add(vuelo);
        }
        return resultado;
    }

    @Override
    public String reservar(ServicioBase servicio, Cliente cliente) {
        return api.bookFlight(servicio.getReferenciaProveedor(), cliente.getNombre());
    }

    @Override
    public void cancelar(String localizador) {
        api.cancelBooking(localizador);
    }
}
