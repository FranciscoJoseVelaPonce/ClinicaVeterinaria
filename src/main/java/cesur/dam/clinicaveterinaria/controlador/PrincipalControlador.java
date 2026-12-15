package cesur.dam.clinicaveterinaria.controlador;

import cesur.dam.clinicaveterinaria.datos.DAO;
import cesur.dam.clinicaveterinaria.modelo.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.net.URL;
import java.util.ResourceBundle;

public class PrincipalControlador implements Initializable {

    @FXML
    private TableView<Mascota> tabla;
    @FXML
    private TableColumn<Mascota, String> cNombre;
    @FXML
    private TableColumn<Mascota, String> cEspecie;
    @FXML
    private TableColumn<Mascota, String> cDueno;

    private DAO<Mascota> mascotaDAO;

    public PrincipalControlador(DAO<Mascota> mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarListado();
    }

    private void cargarListado() {
        cNombre.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getNombre()));
        cEspecie.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getEspecie()));
        cDueno.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getNombreDueno()));
        tabla.setItems(mascotaDAO.findAll());
    }
}
