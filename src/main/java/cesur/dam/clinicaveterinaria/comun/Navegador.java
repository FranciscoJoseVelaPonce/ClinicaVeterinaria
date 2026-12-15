package cesur.dam.clinicaveterinaria.comun;

import cesur.dam.clinicaveterinaria.ClinicaAplicacion;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Navegador {

    private static Stage stage;

    public static void setStage(Stage stage) {
        Navegador.stage = stage;
    }

    public static void navegarA(String fxml, String titulo) {
        FXMLLoader fxmlLoader = new FXMLLoader(ClinicaAplicacion.class.getResource("vistas/" + fxml));
        try {
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle(titulo);
            stage.setScene(scene);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
