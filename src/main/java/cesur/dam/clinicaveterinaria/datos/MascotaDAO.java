package cesur.dam.clinicaveterinaria.datos;

import cesur.dam.clinicaveterinaria.modelo.Mascota;
import cesur.dam.clinicaveterinaria.modelo.Visita;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;

public class MascotaDAO implements DAO<Mascota> {

    private final ObservableList<Mascota> mascotas = FXCollections.observableArrayList();
    private int siguienteId = 1;
    private int siguienteIdVisita = 1;

    public MascotaDAO() {
        Mascota pepote = crear("Pepote", "Perro", LocalDate.of(2019, 3, 12), "Paco Ruiz", "612345678");
        agregarVisita(pepote, new Visita(null, LocalDate.of(2025, 1, 10), "Vacunación", 35.0));
        agregarVisita(pepote, new Visita(null, LocalDate.of(2025, 6, 2), "Revisión", 25.0));

        Mascota thor = crear("Thor", "Perro", LocalDate.of(2021, 7, 1), "Juan López", "655111222");
        agregarVisita(thor, new Visita(null, LocalDate.of(2025, 3, 15), "Cirugía", 180.0));

        Mascota misi = crear("Misi", "Gato", LocalDate.of(2020, 5, 20), "Ana García", "699888777");
        agregarVisita(misi, new Visita(null, LocalDate.of(2025, 2, 11), "Revisión", 25.0));
        agregarVisita(misi, new Visita(null, LocalDate.of(2025, 9, 30), "Vacunación", 40.0));
        agregarVisita(misi, new Visita(null, LocalDate.of(2025, 11, 5), "Desparasitación", 15.0));

        crear("Luna", "Gato", LocalDate.of(2022, 11, 3), "Marta Sánchez", "633444555");

        Mascota tambor = crear("Tambor", "Conejo", LocalDate.of(2023, 2, 14), "Lucía Pérez", "611222333");
        agregarVisita(tambor, new Visita(null, LocalDate.of(2025, 4, 22), "Revisión", 20.0));

        crear("Copo", "Conejo", LocalDate.of(2024, 1, 8), "Pedro Martín", "677666555");
    }

    private Mascota crear(String nombre, String especie, LocalDate fechaNacimiento, String nombreDueno, String telefonoDueno) {
        Mascota mascota = new Mascota();
        mascota.setNombre(nombre);
        mascota.setEspecie(especie);
        mascota.setFechaNacimiento(fechaNacimiento);
        mascota.setNombreDueno(nombreDueno);
        mascota.setTelefonoDueno(telefonoDueno);
        save(mascota);
        return mascota;
    }

    public void agregarVisita(Mascota mascota, Visita visita) {
        visita.setId(siguienteIdVisita++);
        mascota.getVisitas().add(visita);
        mascota.setUltimaVisita(visita.getFecha());
    }

    @Override
    public ObservableList<Mascota> findAll() {
        return mascotas;
    }

    @Override
    public void save(Mascota mascota) {
        mascota.setId(siguienteId++);
        mascotas.add(mascota);
    }

    @Override
    public void delete(Mascota mascota) {
        mascotas.remove(mascota);
    }
}
