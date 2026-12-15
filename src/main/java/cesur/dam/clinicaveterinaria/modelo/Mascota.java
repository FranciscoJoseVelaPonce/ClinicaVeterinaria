package cesur.dam.clinicaveterinaria.modelo;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import lombok.Data;

import java.time.LocalDate;

@Data
public class Mascota {

    private Integer id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String nombreDueno;
    private String telefonoDueno;
    private LocalDate ultimaVisita;
    private ObservableList<Visita> visitas = FXCollections.observableArrayList();
}
