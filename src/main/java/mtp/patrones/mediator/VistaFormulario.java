package mtp.patrones.mediator;

import java.util.List;

/**
 * Lo que el mediador puede pedir a los controles del formulario.
 * La implementa el controlador JavaFX (NuevaReservaController).
 * Gracias a esta interfaz el mediador no importa ninguna clase de JavaFX
 * y se podría probar con una vista falsa, sin abrir ninguna ventana.
 */
public interface VistaFormulario {
    void mostrarServicios(List<String> servicios);
    void activarEquipaje(boolean activo);
    void cambiarAyudas(String preferencias, String fechaInicio, String fechaFin);
    void activarReservar(boolean activo);
    void mostrarPrecio(String precio);
    void mostrarAviso(String aviso);
}
