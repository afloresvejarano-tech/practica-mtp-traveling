package traveling.proveedores;

import java.util.ArrayList;
import java.util.List;

import traveling.creacion.FabricaServicios;
import traveling.dominio.Cliente;
import traveling.dominio.ServicioBase;
import traveling.dominio.ServicioViaje;
import traveling.proveedores.externos.ApiHotelesExterna;
import traveling.proveedores.externos.HabitacionExterna;

// Adapter: traduce nuestra interfaz a la API de hoteles.
// Esta API usa numeros (int) como identificadores y nosotros usamos texto.
public class AdaptadorHoteles implements ProveedorServicios {
    private ApiHotelesExterna api;
    private FabricaServicios fabrica = new FabricaServicios();

    public AdaptadorHoteles(ApiHotelesExterna api) {
        this.api = api;
    }

    @Override
    public List<ServicioViaje> buscar(String destino) {
        List<ServicioViaje> resultado = new ArrayList<>();
        List<HabitacionExterna> habitaciones = api.findRooms(destino);
        for (HabitacionExterna habitacion : habitaciones) {
            ServicioBase hotel = fabrica.crearServicio("HOTEL", destino,
                    habitacion.getHotelName(), habitacion.getPrice());
            hotel.setProveedor(this, "" + habitacion.getRoomId());
            resultado.add(hotel);
        }
        return resultado;
    }

    @Override
    public String reservar(ServicioBase servicio, Cliente cliente) {
        int idHabitacion = Integer.parseInt(servicio.getReferenciaProveedor());
        int confirmacion = api.reserveRoom(idHabitacion, cliente.getNombre());
        return "" + confirmacion;
    }

    @Override
    public void cancelar(String localizador) {
        api.cancelRoom(Integer.parseInt(localizador));
    }
}
