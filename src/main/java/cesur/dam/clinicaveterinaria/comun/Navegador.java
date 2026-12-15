package cesur.dam.clinicaveterinaria.comun;

import cesur.dam.clinicaveterinaria.ClinicaAplicacion;
import cesur.dam.clinicaveterinaria.controlador.AltaControlador;
import cesur.dam.clinicaveterinaria.controlador.FichaControlador;
import cesur.dam.clinicaveterinaria.controlador.PrincipalControlador;
import cesur.dam.clinicaveterinaria.datos.MascotaDAO;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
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

    public static void abrirVentana(String fxml, String titulo) {
        Stage ventana = new Stage();
        ventana.getIcons().add(new Image(ClinicaAplicacion.class.getResourceAsStream("logo.png")));
        ventana.initOwner(stage);
        ventana.initModality(Modality.APPLICATION_MODAL);
        ventana.setTitle(titulo);
        ventana.setScene(cargarEscena(fxml));
        ventana.showAndWait();
    }

    private static Scene cargarEscena(String fxml) {
        FXMLLoader fxmlLoader = new FXMLLoader(ClinicaAplicacion.class.getResource("vistas/" + fxml));

        fxmlLoader.setControllerFactory(tipo -> {
            switch (fxml) {
                case "principal-vista.fxml": return new PrincipalControlador(mascotaDAO);
                case "alta-vista.fxml": return new AltaControlador(mascotaDAO);
                case "ficha-vista.fxml": return new FichaControlador(mascotaDAO);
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
