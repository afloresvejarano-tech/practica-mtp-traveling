package traveling.creacion;

public class BuilderReservaCoche extends BuilderReservaBase {

    @Override
    protected String getTipo() {
        return "COCHE";
    }

    @Override
    public void ponerPreferencias(String preferencias) {
        reserva.setPreferencias("Vehiculo: " + preferencias);
    }
}
