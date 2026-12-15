package cesur.dam.clinicaveterinaria.controlador;

import cesur.dam.clinicaveterinaria.comun.ContextoApp;
import cesur.dam.clinicaveterinaria.datos.MascotaDAO;
import cesur.dam.clinicaveterinaria.modelo.Mascota;
import cesur.dam.clinicaveterinaria.modelo.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class FichaControlador implements Initializable {

    @FXML
    private Label lblTitulo;
    @FXML
    private Label lblNombre;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private TableView<Visita> tablaVisitas;
    @FXML
    private TableColumn<Visita, String> cFecha;
    @FXML
    private TableColumn<Visita, String> cMotivo;
    @FXML
    private TableColumn<Visita, String> cImporte;
    @FXML
    private Label lblTotalMascota;

    private MascotaDAO mascotaDAO;
    private Mascota mascota;
    private final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public FichaControlador(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (ContextoApp.getInstance().getDatos().containsKey("mascota")) {
            mascota = (Mascota) ContextoApp.getInstance().get("mascota");
            cargarFicha();
        }
    }

    private void cargarFicha() {
        lblTitulo.setText("Ficha de " + mascota.getNombre());
        lblNombre.setText(mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        lblDueno.setText(mascota.getNombreDueno());
        lblTelefono.setText(mascota.getTelefonoDueno().isBlank() ? "-" : mascota.getTelefonoDueno());
        lblNacimiento.setText(fecha(mascota.getFechaNacimiento()));
        lblUltimaVisita.setText(fecha(mascota.getUltimaVisita()));

        cFecha.setCellValueFactory(fila -> new SimpleStringProperty(fecha(fila.getValue().getFecha())));
        cMotivo.setCellValueFactory(fila -> new SimpleStringProperty(fila.getValue().getMotivo()));
        cImporte.setCellValueFactory(fila -> new SimpleStringProperty(String.format("%.2f €", fila.getValue().getImporte())));
        tablaVisitas.setItems(mascota.getVisitas());

        actualizarTotalMascota();
    }

    private void actualizarTotalMascota() {
        double total = 0;
        for (Visita visita : mascota.getVisitas()) {
            total += visita.getImporte();
        }
        lblTotalMascota.setText(String.format("Total facturado: %.2f €", total));
    }

    private String fecha(LocalDate fecha) {
        return fecha == null ? "-" : fecha.format(formato);
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        ((Stage) lblTitulo.getScene().getWindow()).close();
    }
}
