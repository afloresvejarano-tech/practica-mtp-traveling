package traveling.creacion;

public class BuilderReservaVuelo extends BuilderReservaBase {

    @Override
    protected String getTipo() {
        return "VUELO";
    }

    @Override
    public void ponerPreferencias(String preferencias) {
        reserva.setPreferencias("Asiento: " + preferencias);
    }

    @Override
    public void ponerEquipaje(String equipaje) {
        reserva.setEquipaje("Equipaje facturado: " + equipaje);
    }
}
