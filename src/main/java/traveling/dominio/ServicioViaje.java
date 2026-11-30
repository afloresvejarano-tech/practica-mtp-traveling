package traveling.dominio;

public interface ServicioViaje {
    String getDescripcion();
    double getPrecio();
    void mostrar(String sangria);
    void reservar(Cliente cliente);
    void cancelar();
}
