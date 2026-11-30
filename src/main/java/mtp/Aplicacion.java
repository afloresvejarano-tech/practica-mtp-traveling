package mtp;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Arranca JavaFX, carga la ventana diseñada en Scene Builder y la muestra.
 * principal.fxml contiene dos pestañas que incluyen nueva_reserva.fxml y mis_reservas.fxml.
 * La ventana tiene formato vertical, como la pantalla de un móvil.
 */
public class Aplicacion extends Application {
    @Override
    public void start(Stage ventana) throws Exception {
        FXMLLoader cargador = new FXMLLoader(
                Aplicacion.class.getResource("/mtp/principal.fxml"));
        Parent contenido = cargador.load();
        ventana.setTitle("Traveling · Reservas de viajes");
        ventana.setScene(new Scene(contenido, 440, 800));
        ventana.setMinWidth(400);
        ventana.setMinHeight(600);
        ventana.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
