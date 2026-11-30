package traveling.proveedores;

import java.util.List;

import traveling.dominio.Cliente;
import traveling.dominio.ServicioBase;
import traveling.dominio.ServicioViaje;

// Adapter: interfaz que espera nuestra plataforma para hablar con cualquier proveedor
public interface ProveedorServicios {
    List<ServicioViaje> buscar(String destino);
    String reservar(ServicioBase servicio, Cliente cliente);
    void cancelar(String localizador);
}
