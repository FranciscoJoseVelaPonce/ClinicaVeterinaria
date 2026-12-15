package cesur.dam.clinicaveterinaria;

import cesur.dam.clinicaveterinaria.comun.Navegador;
import cesur.dam.clinicaveterinaria.datos.MascotaDAO;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class ClinicaAplicacion extends Application {

    @Override
    public void start(Stage stage) {
        stage.getIcons().add(new Image(ClinicaAplicacion.class.getResourceAsStream("logo.png")));
        Navegador.setStage(stage);
        Navegador.setDAO(new MascotaDAO());
        Navegador.navegarA("principal-vista.fxml", "Clínica Huellas");
        stage.show();
    }
}
