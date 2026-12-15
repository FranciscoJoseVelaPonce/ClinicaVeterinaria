package cesur.dam.clinicaveterinaria.datos;

import javafx.collections.ObservableList;

public interface DAO<T> {

    ObservableList<T> findAll();

    void save(T t);

    void delete(T t);
}
