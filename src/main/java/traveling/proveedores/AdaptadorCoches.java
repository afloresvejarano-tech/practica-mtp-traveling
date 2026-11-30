package traveling.proveedores;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import traveling.creacion.FabricaServicios;
import traveling.dominio.Cliente;
import traveling.dominio.ServicioBase;
import traveling.dominio.ServicioViaje;
import traveling.proveedores.externos.ApiCochesExterna;

// Adapter: traduce nuestra interfaz a la API de coches (que devuelve un HashMap)
public class AdaptadorCoches implements ProveedorServicios {
    private ApiCochesExterna api;
    private FabricaServicios fabrica = new FabricaServicios();

    public AdaptadorCoches(ApiCochesExterna api) {
        this.api = api;
    }

    @Override
    public List<ServicioViaje> buscar(String destino) {
        List<ServicioViaje> resultado = new ArrayList<>();
        HashMap<String, Double> flota = api.consultarFlota(destino);
        for (String modelo : flota.keySet()) {
            ServicioBase coche = fabrica.crearServicio("COCHE", destino, modelo, flota.get(modelo));
            coche.setProveedor(this, modelo);
            resultado.add(coche);
        }
        return resultado;
    }

    @Override
    public String reservar(ServicioBase servicio, Cliente cliente) {
        return api.alquilar(servicio.getReferenciaProveedor(), cliente.getNombre());
    }

    @Override
    public void cancelar(String localizador) {
        api.anularContrato(localizador);
    }
}
