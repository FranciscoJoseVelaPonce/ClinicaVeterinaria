package cesur.dam.clinicaveterinaria.comun;

import cesur.dam.clinicaveterinaria.ClinicaAplicacion;
import cesur.dam.clinicaveterinaria.controlador.PrincipalControlador;
import cesur.dam.clinicaveterinaria.datos.MascotaDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Navegador {

    private static Stage stage;
    private static MascotaDAO mascotaDAO;

    public static void setStage(Stage stage) {
        Navegador.stage = stage;
    }

    public static void setDAO(MascotaDAO mascotaDAO) {
        Navegador.mascotaDAO = mascotaDAO;
    }

    public static void navegarA(String fxml, String titulo) {
        stage.setTitle(titulo);
        stage.setScene(cargarEscena(fxml));
    }

    private static Scene cargarEscena(String fxml) {
        FXMLLoader fxmlLoader = new FXMLLoader(ClinicaAplicacion.class.getResource("vistas/" + fxml));

        fxmlLoader.setControllerFactory(tipo -> {
            switch (fxml) {
                case "principal-vista.fxml": return new PrincipalControlador(mascotaDAO);
            }
            throw new IllegalArgumentException("Vista no soportada: " + fxml);
        });

        try {
            return new Scene(fxmlLoader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
