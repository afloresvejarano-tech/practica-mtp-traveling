package traveling.dominio;

public class Hotel extends ServicioBase {
    private String nombreHotel;

    public Hotel(String destino, String nombreHotel, double precio) {
        super(destino, precio);
        this.nombreHotel = nombreHotel;
    }

    @Override
    public String getTipo() {
        return "HOTEL";
    }

    @Override
    public String getDescripcion() {
        return "Hotel " + nombreHotel + " en " + destino;
    }
}
