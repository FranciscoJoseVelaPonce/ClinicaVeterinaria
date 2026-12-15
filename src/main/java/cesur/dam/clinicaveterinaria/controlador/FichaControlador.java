package cesur.dam.clinicaveterinaria.controlador;

import cesur.dam.clinicaveterinaria.comun.ContextoApp;
import cesur.dam.clinicaveterinaria.datos.MascotaDAO;
import cesur.dam.clinicaveterinaria.modelo.Mascota;
import cesur.dam.clinicaveterinaria.modelo.Visita;
import javafx.beans.property.SimpleStringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

public class FichaControlador implements Initializable {

    @FXML
    private Label lblTitulo;
    @FXML
    private TabPane pestanas;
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
    @FXML
    private DatePicker fechaVisita;
    @FXML
    private TextField txtMotivo;
    @FXML
    private TextField txtImporte;
    @FXML
    private Label lblErrorVisita;
    @FXML
    private Label lblNumVisitas;
    @FXML
    private Label lblCosteTotal;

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
            verTotales();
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

    private void verTotales() {
        int numVisitas = 0;
        double costeTotal = 0;
        for (Mascota m : mascotaDAO.findAll()) {
            numVisitas += m.getVisitas().size();
            for (Visita visita : m.getVisitas()) {
                costeTotal += visita.getImporte();
            }
        }
        lblNumVisitas.setText("Número de visitas totales: " + numVisitas);
        lblCosteTotal.setText(String.format("Coste total: %.2f €", costeTotal));
    }

    private String fecha(LocalDate fecha) {
        return fecha == null ? "-" : fecha.format(formato);
    }

    @FXML
    public void registrarVisita(ActionEvent actionEvent) {
        if (fechaVisita.getValue() == null || txtMotivo.getText().isBlank() || txtImporte.getText().isBlank()) {
            lblErrorVisita.setText("La fecha, el motivo y el importe son obligatorios.");
            return;
        }
        double importe;
        try {
            importe = Double.parseDouble(txtImporte.getText().replace(",", "."));
        } catch (NumberFormatException e) {
            lblErrorVisita.setText("El importe tiene que ser un número.");
            return;
        }
        if (importe < 0) {
            lblErrorVisita.setText("El importe no puede ser negativo.");
            return;
        }

        mascotaDAO.agregarVisita(mascota, new Visita(null, fechaVisita.getValue(), txtMotivo.getText().trim(), importe));
        lblUltimaVisita.setText(fecha(mascota.getUltimaVisita()));
        actualizarTotalMascota();
        verTotales();

        lblErrorVisita.setText("");
        fechaVisita.setValue(null);
        txtMotivo.clear();
        txtImporte.clear();
        pestanas.getSelectionModel().selectFirst();
    }

    @FXML
    public void volver(ActionEvent actionEvent) {
        ((Stage) lblTitulo.getScene().getWindow()).close();
    }
}
