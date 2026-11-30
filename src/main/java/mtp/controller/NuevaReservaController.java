package mtp.controller;

import java.util.List;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import mtp.modelo.FormularioReserva;
import mtp.patrones.mediator.MediadorFormulario;
import mtp.patrones.mediator.MediadorNuevaReserva;
import mtp.patrones.mediator.VistaFormulario;
import mtp.service.TravelingService;

/**
 * Controlador de la pestaña "Nueva reserva" (nueva_reserva.fxml).
 * Solo lee y escribe controles:
 * - cada evento se lo pasa al MEDIADOR, que decide qué hacer con los demás controles;
 * - el botón Reservar llama al servicio, que ejecuta un COMMAND del núcleo.
 * No contiene reglas de validación ni cálculos de precio.
 */
public class NuevaReservaController implements VistaFormulario {
    @FXML private TextField campoNombre;
    @FXML private TextField campoEmail;
    @FXML private TextField campoDni;
    @FXML private ComboBox<String> selectorTipo;
    @FXML private TextField campoDestino;
    @FXML private ListView<String> listaServicios;
    @FXML private TextField campoFechaInicio;
    @FXML private TextField campoFechaFin;
    @FXML private TextField campoPreferencias;
    @FXML private TextField campoEquipaje;
    @FXML private TextField campoSolicitudes;
    @FXML private CheckBox checkSeguro;
    @FXML private CheckBox checkProteccion;
    @FXML private CheckBox checkEquipajeExtra;
    @FXML private CheckBox checkPrioritario;
    @FXML private ComboBox<String> selectorPolitica;
    @FXML private Label etiquetaPrecio;
    @FXML private Button botonReservar;
    @FXML private Label etiquetaAviso;

    private TravelingService servicio = TravelingService.getInstancia();
    private MediadorFormulario mediador;

    @FXML
    private void initialize() {
        // El mediador se crea antes de dar valores a los ComboBox,
        // porque al cambiar su valor JavaFX ya lanza el evento onAction.
        mediador = new MediadorNuevaReserva(this, servicio);

        selectorPolitica.getItems().addAll(servicio.getPoliticas());
        selectorPolitica.setValue("Estándar");
        selectorTipo.getItems().addAll(servicio.getTiposServicio());
        selectorTipo.setValue("VUELO");
    }

    // ---------- Eventos de la pantalla: todos se reenvían al mediador ----------

    @FXML
    private void tipoCambiado() {
        mediador.tipoCambiado(selectorTipo.getValue());
    }

    @FXML
    private void buscar() {
        mediador.buscarPulsado(selectorTipo.getValue(), campoDestino.getText());
    }

    @FXML
    private void datosCambiados() {
        mediador.datosCambiados(leerFormulario());
    }

    // Botón Reservar: el servicio crea un ComandoCrearReserva y lo ejecuta (Command)
    @FXML
    private void reservar() {
        try {
            String id = servicio.reservar(leerFormulario());
            mediador.reservaRealizada(id);
        } catch (IllegalArgumentException error) {
            mostrarAviso("Error: " + error.getMessage());
        }
    }

    @FXML
    private void limpiar() {
        campoDestino.clear();
        campoFechaInicio.clear();
        campoFechaFin.clear();
        campoPreferencias.clear();
        campoEquipaje.clear();
        campoSolicitudes.clear();
        checkSeguro.setSelected(false);
        checkProteccion.setSelected(false);
        checkEquipajeExtra.setSelected(false);
        checkPrioritario.setSelected(false);
        selectorPolitica.setValue("Estándar");
        mediador.tipoCambiado(selectorTipo.getValue());
    }

    // Copia lo escrito en los controles a un objeto Java normal
    private FormularioReserva leerFormulario() {
        FormularioReserva datos = new FormularioReserva();
        datos.setNombre(campoNombre.getText());
        datos.setEmail(campoEmail.getText());
        datos.setDni(campoDni.getText());
        datos.setTipo(selectorTipo.getValue());
        datos.setDestino(campoDestino.getText());
        datos.setServicioElegido(listaServicios.getSelectionModel().getSelectedIndex());
        datos.setFechaInicio(campoFechaInicio.getText());
        datos.setFechaFin(campoFechaFin.getText());
        datos.setPreferencias(campoPreferencias.getText());
        datos.setEquipaje(campoEquipaje.getText());
        datos.setSolicitudes(campoSolicitudes.getText());
        datos.setSeguro(checkSeguro.isSelected());
        datos.setProteccion(checkProteccion.isSelected());
        datos.setEquipajeExtra(checkEquipajeExtra.isSelected());
        datos.setPrioritario(checkPrioritario.isSelected());
        datos.setPolitica(selectorPolitica.getValue());
        return datos;
    }

    // ---------- VistaFormulario: lo que el mediador puede pedir a la pantalla ----------

    @Override
    public void mostrarServicios(List<String> servicios) {
        listaServicios.getItems().setAll(servicios);
    }

    @Override
    public void activarEquipaje(boolean activo) {
        campoEquipaje.setDisable(!activo);
        checkEquipajeExtra.setDisable(!activo);
        if (!activo) {
            campoEquipaje.clear();
            checkEquipajeExtra.setSelected(false);
        }
    }

    @Override
    public void cambiarAyudas(String preferencias, String fechaInicio, String fechaFin) {
        campoPreferencias.setPromptText(preferencias);
        campoFechaInicio.setPromptText(fechaInicio);
        campoFechaFin.setPromptText(fechaFin);
    }

    @Override
    public void activarReservar(boolean activo) {
        botonReservar.setDisable(!activo);
    }

    @Override
    public void mostrarPrecio(String precio) {
        etiquetaPrecio.setText(precio);
    }

    @Override
    public void mostrarAviso(String aviso) {
        etiquetaAviso.setText(aviso);
    }
}
