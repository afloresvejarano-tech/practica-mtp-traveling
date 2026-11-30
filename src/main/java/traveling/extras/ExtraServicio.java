package traveling.extras;

import traveling.dominio.Cliente;
import traveling.dominio.ServicioViaje;

// Decorator: un extra envuelve a otro ServicioViaje y le suma su precio.
// Todo lo demas lo delega en el servicio envuelto.
public abstract class ExtraServicio implements ServicioViaje {
    protected ServicioViaje servicio;

    public ExtraServicio(ServicioViaje servicio) {
        this.servicio = servicio;
    }

    public abstract String getNombreExtra();

    public abstract double getPrecioExtra();

    @Override
    public String getDescripcion() {
        return servicio.getDescripcion() + " + " + getNombreExtra();
    }

    @Override
    public double getPrecio() {
        return servicio.getPrecio() + getPrecioExtra();
    }

    @Override
    public void mostrar(String sangria) {
        servicio.mostrar(sangria);
        System.out.println(sangria + "    + " + getNombreExtra() + " (" + getPrecioExtra() + " EUR)");
    }

    @Override
    public void reservar(Cliente cliente) {
        servicio.reservar(cliente);
    }

    @Override
    public void cancelar() {
        servicio.cancelar();
    }
}
