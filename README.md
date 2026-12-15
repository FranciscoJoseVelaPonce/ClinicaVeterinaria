# ClinicaVeterinaria

Aplicación de escritorio hecha con JavaFX para que el personal de una clínica veterinaria gestione las mascotas que atiende y sus visitas. Los datos se guardan en memoria: al arrancar ya hay datos de ejemplo y los cambios se pierden al cerrar la aplicación.

## Ejecución

Ejecutar la clase `cesur.dam.clinicaveterinaria.Launcher` desde IntelliJ, o desde la carpeta del proyecto:

```
mvn javafx:run
```

## Estructura del proyecto

```
src/main/java/cesur/dam/clinicaveterinaria
├── Launcher.java              arranca la aplicación
├── ClinicaAplicacion.java     abre la ventana principal y pone el icono
├── comun
│   ├── Navegador.java         carga las vistas y les pasa el DAO a los controladores
│   └── ContextoApp.java       guarda la mascota seleccionada para abrir su ficha
├── controlador
│   ├── PrincipalControlador.java
│   ├── AltaControlador.java
│   └── FichaControlador.java
├── datos
│   ├── DAO.java               interfaz de la capa de datos
│   └── MascotaDAO.java        lista en memoria con los datos de ejemplo
└── modelo
    ├── Mascota.java
    └── Visita.java

src/main/resources/cesur/dam/clinicaveterinaria
├── estilos.css                hoja de estilos única (manual de estilo)
├── logo.png
└── vistas
    ├── principal-vista.fxml
    ├── alta-vista.fxml
    └── ficha-vista.fxml
```

## Ventanas e historias de usuario

**Ventana principal**
- H1 Listado de mascotas: tabla con nombre, especie y dueño.
- H2 Búsqueda: buscador por nombre y filtro por especie que se aplican al momento.
- H3 Baja de mascota: botón Eliminar que pide confirmación antes de borrar.
- H4 Resumen: mascotas de cada especie y total facturado por la clínica, siempre visible.

**Ventana de alta de mascota**
- H5 Alta de mascota: formulario con nombre, especie, fecha de nacimiento, dueño y teléfono. Nombre, especie y dueño son obligatorios y el teléfono solo admite números.

**Ventana de ficha de mascota**
- H6 Ficha de mascota: datos de la mascota, historial de visitas y total facturado por ella.
- H7 Registrar visita: fecha, motivo e importe; la visita aparece al momento en el historial.
- H8 Ver totales: número de visitas y coste total de la clínica, actualizados al registrar visitas.

## Datos de ejemplo

Al arrancar hay 6 mascotas de 3 especies (2 perros, 2 gatos y 2 conejos), algunas con visitas y otras sin ninguna.
