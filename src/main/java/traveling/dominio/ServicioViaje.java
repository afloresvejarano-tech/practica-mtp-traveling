package traveling.dominio;

// Interfaz comun para todo lo que se puede reservar:
// servicios sueltos (Vuelo, Hotel, Coche), servicios con extras (Decorator)
// y paquetes (Composite).
public interface ServicioViaje {
    String getDescripcion();
    double getPrecio();
    void mostrar(String sangria);
    void reservar(Cliente cliente);
    void cancelar();
}
