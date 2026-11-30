package traveling.creacion;

// Se anadio en la fase estructural para reservar paquetes
public class BuilderReservaPaquete extends BuilderReservaBase {

    @Override
    protected String getTipo() {
        return "PAQUETE";
    }
}
