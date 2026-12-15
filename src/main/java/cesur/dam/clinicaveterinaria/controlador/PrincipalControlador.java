package cesur.dam.clinicaveterinaria.controlador;

import cesur.dam.clinicaveterinaria.comun.ContextoApp;
import cesur.dam.clinicaveterinaria.comun.Navegador;
import cesur.dam.clinicaveterinaria.datos.DAO;
import cesur.dam.clinicaveterinaria.modelo.Mascota;
import cesur.dam.clinicaveterinaria.modelo.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.TreeMap;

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
    @FXML
    private Label lblEspecies;
    @FXML
    private Label lblFacturado;

    private DAO<Mascota> mascotaDAO;
    private FilteredList<Mascota> filtradas;

    public PrincipalControlador(DAO<Mascota> mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cargarListado();
        prepararBusqueda();
        actualizarResumen();
        mascotaDAO.findAll().addListener((ListChangeListener<Mascota>) cambio -> actualizarResumen());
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

    private void actualizarResumen() {
        TreeMap<String, Integer> porEspecie = new TreeMap<>();
        double totalFacturado = 0;
        for (Mascota mascota : mascotaDAO.findAll()) {
            porEspecie.put(mascota.getEspecie(), porEspecie.getOrDefault(mascota.getEspecie(), 0) + 1);
            for (Visita visita : mascota.getVisitas()) {
                totalFacturado += visita.getImporte();
            }
        }
        String texto = "";
        for (String especie : porEspecie.keySet()) {
            texto += especie + ": " + porEspecie.get(especie) + "     ";
        }
        lblEspecies.setText(texto);
        lblFacturado.setText(String.format("Total facturado: %.2f €", totalFacturado));
    }

    @FXML
    public void verHistorial(ActionEvent actionEvent) {
        Mascota mascota = tabla.getSelectionModel().getSelectedItem();
        if (mascota == null) {
            Alert aviso = new Alert(Alert.AlertType.WARNING, "Selecciona primero una mascota de la lista.");
            aviso.initOwner(tabla.getScene().getWindow());
            aviso.showAndWait();
            return;
        }
        ContextoApp.getInstance().put("mascota", mascota);
        Navegador.abrirVentana("ficha-vista.fxml", "Ficha de " + mascota.getNombre());
        actualizarResumen();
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

    @FXML
    public void nuevaMascota(ActionEvent actionEvent) {
        Navegador.abrirVentana("alta-vista.fxml", "Alta de mascota");
    }
}
