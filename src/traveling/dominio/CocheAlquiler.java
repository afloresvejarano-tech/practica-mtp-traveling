package traveling.dominio;

public class CocheAlquiler extends ServicioBase {
    private String modelo;

    public CocheAlquiler(String destino, String modelo, double precio) {
        super(destino, precio);
        this.modelo = modelo;
    }

    @Override
    public String getTipo() {
        return "COCHE";
    }

    @Override
    public String getDescripcion() {
        return "Coche " + modelo + " en " + destino;
    }
}
