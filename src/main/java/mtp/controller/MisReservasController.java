package mtp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import mtp.patrones.adapter.VistaReserva;
import mtp.service.TravelingService;
import traveling.dominio.Reserva;
import traveling.eventos.ObservadorReserva;

public class MisReservasController implements ObservadorReserva {
    @FXML private ListView<VistaReserva> listaReservas;
    @FXML private Label etiquetaEstado;
    @FXML private Label etiquetaDetalle;
    @FXML private CheckBox checkEncolar;
    @FXML private Button botonPendientes;
    @FXML private ComboBox<String> selectorPolitica;
    @FXML private Label etiquetaMensaje;
    @FXML private ListView<String> listaEventos;
    @FXML private ListView<String> listaHistorial;

    private TravelingService servicio = TravelingService.getInstancia();

    private static final String ESTILO_ESTADO = "-fx-font-size: 20; -fx-font-weight: bold; -fx-text-fill: ";

    @FXML
    private void initialize() {
        servicio.registrarObservador(this);
        selectorPolitica.getItems().addAll(servicio.getPoliticas());
        selectorPolitica.setValue("Estándar");
        refrescar();
        etiquetaMensaje.setText("Aquí aparecerán las reservas que crees.");
    }

    @Override
    public void actualizar(Reserva reserva, String evento) {
        listaEventos.getItems().add(0, "Reserva " + reserva.getId() + " → " + evento
                + " (" + reserva.getCliente().getNombre() + ")");
        refrescar();
    }

    @FXML
    private void confirmar() {
        operar("CONFIRMAR");
    }

    @FXML
    private void pagar() {
        operar("PAGAR");
    }

    @FXML
    private void completar() {
        operar("COMPLETAR");
    }

    @FXML
    private void cancelar() {
        operar("CANCELAR");
    }

    private void operar(String operacion) {
        VistaReserva seleccionada = listaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            etiquetaMensaje.setText("Selecciona primero una reserva de la lista.");
            return;
        }
        String resultado = servicio.ejecutarOperacion(operacion, seleccionada.getId(),
                checkEncolar.isSelected());
        etiquetaMensaje.setText(resultado);
        refrescar();
    }

    @FXML
    private void ejecutarPendientes() {
        int pendientes = servicio.getNumeroPendientes();
        servicio.ejecutarPendientes();
        etiquetaMensaje.setText("Ejecutadas " + pendientes + " operaciones pendientes.");
        refrescar();
    }

    @FXML
    private void aplicarPolitica() {
        VistaReserva seleccionada = listaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            etiquetaMensaje.setText("Selecciona primero una reserva de la lista.");
            return;
        }
        servicio.cambiarPolitica(seleccionada.getId(), selectorPolitica.getValue());
        etiquetaMensaje.setText("Política " + selectorPolitica.getValue() + " aplicada a "
                + seleccionada.getId() + ".");
        refrescar();
    }

    @FXML
    private void reservaSeleccionada() {
        mostrarDetalle();
    }

    private void refrescar() {
        int posicion = listaReservas.getSelectionModel().getSelectedIndex();
        listaReservas.getItems().setAll(servicio.getReservas());
        if (posicion < 0) {
            posicion = listaReservas.getItems().size() - 1;
        }
        listaReservas.getSelectionModel().select(posicion);
        mostrarDetalle();

        listaHistorial.getItems().setAll(servicio.getHistorial());
        botonPendientes.setText("Ejecutar pendientes (" + servicio.getNumeroPendientes() + ")");
    }

    private void mostrarDetalle() {
        VistaReserva seleccionada = listaReservas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            etiquetaEstado.setText("Sin reservas");
            etiquetaEstado.setStyle(ESTILO_ESTADO + "#52677b;");
            etiquetaDetalle.setText("Crea una reserva en la pestaña \"Nueva reserva\".");
            return;
        }
        etiquetaEstado.setText(seleccionada.getId() + " · " + seleccionada.getEstado());
        etiquetaEstado.setStyle(ESTILO_ESTADO + seleccionada.getColorEstado() + ";");
        etiquetaDetalle.setText(seleccionada.getDetalle()
                + "\nPuntos de fidelización del cliente: " + servicio.getPuntos(seleccionada.getId()));
    }
}
