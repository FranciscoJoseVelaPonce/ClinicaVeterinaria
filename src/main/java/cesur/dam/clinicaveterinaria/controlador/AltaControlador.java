package cesur.dam.clinicaveterinaria.controlador;

import cesur.dam.clinicaveterinaria.datos.DAO;
import cesur.dam.clinicaveterinaria.modelo.Mascota;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

public class AltaControlador implements Initializable {

    @FXML
    private TextField txtNombre;
    @FXML
    private ComboBox<String> comboEspecie;
    @FXML
    private TextField txtDueno;
    @FXML
    private DatePicker fechaNacimiento;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Label lblError;

    private DAO<Mascota> mascotaDAO;

    public AltaControlador(DAO<Mascota> mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        comboEspecie.getItems().addAll("Perro", "Gato", "Conejo", "Ave");
    }

    @FXML
    public void guardarMascota(ActionEvent actionEvent) {
        if (txtNombre.getText().isBlank() || comboEspecie.getValue() == null || txtDueno.getText().isBlank()) {
            lblError.setText("El nombre, la especie y el dueño son obligatorios.");
            return;
        }
        if (!txtTelefono.getText().isBlank() && !txtTelefono.getText().matches("\\d+")) {
            lblError.setText("El teléfono solo puede tener números.");
            return;
        }

        Mascota mascota = new Mascota();
        mascota.setNombre(txtNombre.getText().trim());
        mascota.setEspecie(comboEspecie.getValue());
        mascota.setNombreDueno(txtDueno.getText().trim());
        mascota.setFechaNacimiento(fechaNacimiento.getValue());
        mascota.setTelefonoDueno(txtTelefono.getText().trim());
        mascotaDAO.save(mascota);
        cerrar();
    }

    @FXML
    public void cancelar(ActionEvent actionEvent) {
        cerrar();
    }

    private void cerrar() {
        ((Stage) txtNombre.getScene().getWindow()).close();
    }
}
