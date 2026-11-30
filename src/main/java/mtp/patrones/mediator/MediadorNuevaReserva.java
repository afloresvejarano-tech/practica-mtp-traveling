package mtp.patrones.mediator;

import java.util.ArrayList;
import java.util.List;

import mtp.modelo.FormularioReserva;
import mtp.patrones.strategy.EstrategiaValidacion;
import mtp.patrones.strategy.SelectorValidacion;
import mtp.service.TravelingService;

/**
 * Mediador concreto de la pantalla "Nueva reserva". Reglas de coordinación:
 * - Al cambiar el tipo de servicio: se vacía la lista de resultados, se activa o
 *   desactiva el equipaje, cambian las ayudas de los campos y la política de validación.
 * - Al buscar: se rellena la lista de servicios.
 * - Al cambiar cualquier dato: se valida con la Strategy del tipo actual, se recalcula
 *   el precio y se activa el botón Reservar solo si todo es correcto.
 * - Al reservar: se vacía la lista y se desactiva Reservar hasta la próxima búsqueda.
 */
public class MediadorNuevaReserva implements MediadorFormulario {
    private VistaFormulario vista;
    private TravelingService servicio;
    private EstrategiaValidacion validacion;

    public MediadorNuevaReserva(VistaFormulario vista, TravelingService servicio) {
        this.vista = vista;
        this.servicio = servicio;
        this.validacion = SelectorValidacion.seleccionar("VUELO");
    }

    @Override
    public void tipoCambiado(String tipo) {
        // Strategy: la política de validación cambia en tiempo de ejecución
        validacion = SelectorValidacion.seleccionar(tipo);

        if (tipo.equals("VUELO")) {
            vista.cambiarAyudas("Asiento (ventana, pasillo...)", "Fecha de ida", "Fecha de vuelta (opcional)");
        } else if (tipo.equals("HOTEL")) {
            vista.cambiarAyudas("Habitación (doble, suite...)", "Fecha de entrada", "Fecha de salida");
        } else {
            vista.cambiarAyudas("Vehículo (automático, GPS...)", "Fecha de recogida", "Fecha de devolución");
        }
        vista.activarEquipaje(!tipo.equals("HOTEL"));   // en un hotel no hay equipaje

        // Los resultados de otro tipo ya no valen
        vista.mostrarServicios(new ArrayList<String>());
        vista.mostrarPrecio("—");
        vista.activarReservar(false);
        vista.mostrarAviso("Escribe un destino y pulsa Buscar.");
    }

    @Override
    public void buscarPulsado(String tipo, String destino) {
        if (destino == null || destino.trim().isEmpty()) {
            vista.mostrarAviso("Escribe un destino antes de buscar.");
            return;
        }
        List<String> encontrados = servicio.buscarServicios(tipo, destino.trim());
        vista.mostrarServicios(encontrados);
        vista.mostrarPrecio("—");
        vista.activarReservar(false);
        vista.mostrarAviso(encontrados.size() + " resultados en " + destino.trim() + ". Elige uno.");
    }

    @Override
    public void datosCambiados(FormularioReserva datos) {
        if (datos.getServicioElegido() >= 0) {
            vista.mostrarPrecio(String.format("%.2f EUR", servicio.calcularPrecio(datos)));
        } else {
            vista.mostrarPrecio("—");
        }

        String error = validacion.validar(datos);
        if (error.isEmpty()) {
            vista.activarReservar(true);
            vista.mostrarAviso("Todo correcto (" + validacion.getNombre() + "). Ya puedes reservar.");
        } else {
            vista.activarReservar(false);
            vista.mostrarAviso(error);
        }
    }

    @Override
    public void reservaRealizada(String idReserva) {
        vista.mostrarServicios(new ArrayList<String>());
        vista.mostrarPrecio("—");
        vista.activarReservar(false);
        vista.mostrarAviso("Reserva " + idReserva + " creada. Puedes verla en \"Mis reservas\".");
    }
}
