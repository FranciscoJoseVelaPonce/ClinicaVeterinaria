package cesur.dam.clinicaveterinaria;

import cesur.dam.clinicaveterinaria.comun.Navegador;
import javafx.application.Application;
import javafx.stage.Stage;

public class ClinicaAplicacion extends Application {

    @Override
    public void start(Stage stage) {
        Navegador.setStage(stage);
        Navegador.navegarA("principal-vista.fxml", "Clínica Huellas");
        stage.show();
    }
}
