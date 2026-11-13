package traveling.creacion;

public class BuilderReservaHotel extends BuilderReservaBase {

    @Override
    protected String getTipo() {
        return "HOTEL";
    }

    @Override
    public void ponerPreferencias(String preferencias) {
        reserva.setPreferencias("Habitacion: " + preferencias);
    }

    // En un hotel no se reserva equipaje
    @Override
    public void ponerEquipaje(String equipaje) {
        System.out.println("El equipaje no aplica a reservas de hotel");
    }
}
