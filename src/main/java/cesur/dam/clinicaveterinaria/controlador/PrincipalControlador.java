package cesur.dam.clinicaveterinaria.controlador;

import cesur.dam.clinicaveterinaria.datos.DAO;
import cesur.dam.clinicaveterinaria.modelo.Mascota;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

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
    @FXML
    private TextField txtBuscar;
    @FXML
    private ChoiceBox<String> choiceEspecie;

    private DAO<Mascota> mascotaDAO;
    private FilteredList<Mascota> filtradas;

    public PrincipalControlador(DAO<Mascota> mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarListado();
        prepararBusqueda();
    }

    private void cargarListado() {
        cNombre.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getNombre()));
        cEspecie.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getEspecie()));
        cDueno.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getNombreDueno()));
        filtradas = new FilteredList<>(mascotaDAO.findAll());
        tabla.setItems(filtradas);
    }

    private void prepararBusqueda() {
        choiceEspecie.getItems().addAll("Todas", "Perro", "Gato", "Conejo", "Ave");
        choiceEspecie.setValue("Todas");
        txtBuscar.textProperty().addListener((observable, anterior, nuevo) -> buscarMascotas());
        choiceEspecie.valueProperty().addListener((observable, anterior, nuevo) -> buscarMascotas());
    }

    private void buscarMascotas() {
        String texto = txtBuscar.getText().toLowerCase();
        String especie = choiceEspecie.getValue();
        filtradas.setPredicate(mascota -> mascota.getNombre().toLowerCase().contains(texto)
                && (especie.equals("Todas") || mascota.getEspecie().equals(especie)));
    }

    @FXML
    public void eliminarMascota(ActionEvent actionEvent) {
        Mascota mascota = tabla.getSelectionModel().getSelectedItem();
        if (mascota == null) {
            Alert aviso = new Alert(Alert.AlertType.WARNING, "Selecciona primero una mascota de la lista.");
            aviso.initOwner(tabla.getScene().getWindow());
            aviso.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION, "¿Estás seguro de que quieres borrar a \"" + mascota.getNombre() + "\"?");
        confirmacion.setHeaderText("Baja de mascota");
        confirmacion.initOwner(tabla.getScene().getWindow());
        if (confirmacion.showAndWait().get() == ButtonType.OK) {
            mascotaDAO.delete(mascota);
        }
    }
}
