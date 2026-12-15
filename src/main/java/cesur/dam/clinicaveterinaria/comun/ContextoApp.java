package cesur.dam.clinicaveterinaria.comun;

import javafx.collections.FXCollections;
import javafx.collections.ObservableMap;

public class ContextoApp {

    private static final ContextoApp INSTANCIA = new ContextoApp();

    private final ObservableMap<String, Object> datos = FXCollections.observableHashMap();

    private ContextoApp() {
    }

    public static ContextoApp getInstance() {
        return INSTANCIA;
    }

    public ObservableMap<String, Object> getDatos() {
        return datos;
    }

    public Object get(String clave) {
        return datos.get(clave);
    }

    public void put(String clave, Object valor) {
        datos.put(clave, valor);
    }
}
