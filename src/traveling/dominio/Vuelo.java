package traveling.dominio;

public class Vuelo extends ServicioBase {
    private String aerolinea;

    public Vuelo(String destino, String aerolinea, double precio) {
        super(destino, precio);
        this.aerolinea = aerolinea;
    }

    @Override
    public String getTipo() {
        return "VUELO";
    }

    @Override
    public String getDescripcion() {
        return "Vuelo a " + destino + " con " + aerolinea;
    }
}
