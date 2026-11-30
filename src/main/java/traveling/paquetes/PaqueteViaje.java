package traveling.paquetes;

import java.util.ArrayList;
import java.util.List;

import traveling.dominio.Cliente;
import traveling.dominio.ServicioViaje;

// Composite: un paquete contiene servicios u otros paquetes.
// Cada operacion se repite en todos sus componentes.
public class PaqueteViaje implements ServicioViaje {
    private String nombre;
    private List<ServicioViaje> componentes = new ArrayList<>();

    public PaqueteViaje(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(ServicioViaje servicio) {
        componentes.add(servicio);
    }

    public void eliminar(ServicioViaje servicio) {
        componentes.remove(servicio);
    }

    @Override
    public String getDescripcion() {
        return "Paquete " + nombre;
    }

    @Override
    public double getPrecio() {
        double total = 0;
        for (ServicioViaje componente : componentes) {
            total = total + componente.getPrecio();
        }
        return total;
    }

    @Override
    public void mostrar(String sangria) {
        System.out.println(sangria + "+ " + getDescripcion() + " | total " + getPrecio() + " EUR");
        for (ServicioViaje componente : componentes) {
            componente.mostrar(sangria + "    ");
        }
    }

    @Override
    public void reservar(Cliente cliente) {
        for (ServicioViaje componente : componentes) {
            componente.reservar(cliente);
        }
    }

    @Override
    public void cancelar() {
        for (ServicioViaje componente : componentes) {
            componente.cancelar();
        }
    }
}
