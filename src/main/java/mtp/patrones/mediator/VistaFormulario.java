package mtp.patrones.mediator;

import java.util.List;

public interface VistaFormulario {
    void mostrarServicios(List<String> servicios);
    void activarEquipaje(boolean activo);
    void cambiarAyudas(String preferencias, String fechaInicio, String fechaFin);
    void activarReservar(boolean activo);
    void mostrarPrecio(String precio);
    void mostrarAviso(String aviso);
}
