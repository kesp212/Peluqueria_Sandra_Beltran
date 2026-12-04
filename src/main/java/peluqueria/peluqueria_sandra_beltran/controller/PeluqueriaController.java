package peluqueria.peluqueria_sandra_beltran.controller;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.ComboBoxTableCell;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.VBox;
import javafx.util.converter.IntegerStringConverter;

import peluqueria.peluqueria_sandra_beltran.modelo.Cliente;
import peluqueria.peluqueria_sandra_beltran.modelo.CortePelo;
import peluqueria.peluqueria_sandra_beltran.modelo.Servicio;
import peluqueria.peluqueria_sandra_beltran.modelo.Tinturado;
import peluqueria.peluqueria_sandra_beltran.repository.Repositorio;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.UUID;

public class PeluqueriaController {

    private final ObservableList<Servicio> servicios =
            FXCollections.observableArrayList();

    private final Repositorio repositorio = new Repositorio();

    @FXML private TextField txtIngreseNombre;
    @FXML private TextField txtIngreseRut;
    @FXML private TextField txtIngreseNum;
    @FXML private TextField txtFecha;
    @FXML private TextField txtHora;

    @FXML private ComboBox<String> cmbServicio;
    @FXML private ComboBox<CortePelo.TipoCorte> cmbTipoCorte;
    @FXML private ComboBox<Tinturado.LargoCabello> cmbTipoLargo;

    @FXML private CheckBox chkPeinadoEspecial;
    @FXML private CheckBox chkDecoloracion;

    @FXML private TableView<Servicio> tableCliente;

    @FXML private TableColumn<Servicio, String> colRut;
    @FXML private TableColumn<Servicio, String> colNombre;
    @FXML private TableColumn<Servicio, Integer> colTelefono;
    @FXML private TableColumn<Servicio, String> colServicio;
    @FXML private TableColumn<Servicio, Servicio.Estado> colEstado;
    @FXML private TableColumn<Servicio, Double> colCosto;
    @FXML private TableColumn<Servicio, String> colFecha;
    @FXML private TableColumn<Servicio, String> colHora;

    @FXML private Button btnEliminar;
    @FXML private Button btnModificar;
    @FXML private Button btnAgendar;
    @FXML private Button btnVerAgenda;
    @FXML private Button btnGrabar;
    @FXML private Button btnGuardar;

    @FXML private VBox vBoxDatosCliente;
    @FXML private VBox vBoxDatosServicio;

    @FXML private Label lblMensaje;


    // Inicialización de la interfaz
    @FXML
    private void initialize() {

        cmbServicio.setItems(
                FXCollections.observableArrayList(
                        "Corte de pelo",
                        "Tinturado"
                )
        );

        cmbTipoCorte.setItems(
                FXCollections.observableArrayList(
                        CortePelo.TipoCorte.values()
                )
        );

        cmbTipoLargo.setItems(
                FXCollections.observableArrayList(
                        Tinturado.LargoCabello.values()
                )
        );

        tableCliente.setVisible(false);

        btnEliminar.setVisible(false);
        btnModificar.setVisible(false);
        btnVerAgenda.setVisible(true);
        btnAgendar.setVisible(false);
        btnGrabar.setVisible(true);
        btnGuardar.setVisible(false);

        cmbTipoCorte.setDisable(true);
        cmbTipoLargo.setDisable(true);

        chkPeinadoEspecial.setDisable(true);
        chkDecoloracion.setDisable(true);

        vBoxDatosCliente.setVisible(true);
        vBoxDatosServicio.setVisible(true);

        configurarColumnas();

        tableCliente.setItems(servicios);
        cargarServicios();
    }


    private void cargarServicios() {

        try {

            servicios.setAll(repositorio.listarTodos());

        } catch (SQLException e) {

            mostrarMensaje("Error al cargar la agenda: " + e.getMessage());
        }
    }


    // Configuración de las columnas de la TableView
    private void configurarColumnas() {

        colRut.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getCliente().getRut()
                )
        );

        colNombre.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getCliente().getNombre()
                )
        );

        colTelefono.setCellValueFactory(cell ->
                new SimpleIntegerProperty(
                        cell.getValue().getCliente().getTelefono()
                ).asObject()
        );

        colServicio.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getTipoServicio()
                )
        );

        colEstado.setCellValueFactory(cell ->
                new SimpleObjectProperty<>(
                        cell.getValue().getEstadoServicio()
                )
        );

        colFecha.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getFecha()
                )
        );

        colHora.setCellValueFactory(cell ->
                new SimpleStringProperty(
                        cell.getValue().getHora()
                )
        );

        colCosto.setCellValueFactory(cell ->
                new SimpleObjectProperty<>(
                        cell.getValue().calcularCosto()
                )
        );

        // Estas columnas no deben modificarse manualmente.
        colServicio.setEditable(false);
        colCosto.setEditable(false);
    }


    // Activa los campos correspondientes al servicio seleccionado
    @FXML
    private void setVisibilidad() {

        String servicioSeleccionado = cmbServicio.getValue();

        if (servicioSeleccionado == null) {
            cmbTipoLargo.setDisable(true);
            chkDecoloracion.setDisable(true);
            cmbTipoCorte.setDisable(true);
            chkPeinadoEspecial.setDisable(true);
            return;
        }

        if (servicioSeleccionado.equalsIgnoreCase("Corte de pelo")) {

            cmbTipoLargo.setDisable(true);
            chkDecoloracion.setDisable(true);

            cmbTipoCorte.setDisable(false);
            chkPeinadoEspecial.setDisable(false);

        } else if (servicioSeleccionado.equalsIgnoreCase("Tinturado")) {

            cmbTipoLargo.setDisable(false);
            chkDecoloracion.setDisable(false);

            cmbTipoCorte.setDisable(true);
            chkPeinadoEspecial.setDisable(true);
        }
    }


    // Cambia desde la agenda hacia el formulario
    @FXML
    private void onAgendar() {

        vBoxDatosServicio.setVisible(true);
        vBoxDatosCliente.setVisible(true);

        tableCliente.setVisible(false);

        btnGrabar.setVisible(true);
        btnVerAgenda.setVisible(true);
        btnAgendar.setVisible(false);

        btnEliminar.setVisible(false);
        btnModificar.setVisible(false);
    }


    // Registra un nuevo servicio
    @FXML
    private void onGrabar() {

        try {

            Servicio nuevoServicio = crear();

            repositorio.agregar(nuevoServicio);

            servicios.add(nuevoServicio);

            mostrarMensaje("¡Servicio agendado con éxito!");

            limpiarFormulario();

        } catch (NumberFormatException e) {

            mostrarMensaje(
                    "Error: el teléfono debe contener solamente números"
            );

        } catch (IllegalArgumentException e) {

            mostrarMensaje("Error: " + e.getMessage());

        } catch (SQLException e) {

            mostrarMensaje("Error al guardar en la base de datos: " + e.getMessage());
        }
    }


    // Activa la edición de la TableView
    @FXML
    private void onModificar() {

        Servicio seleccionado =
                tableCliente.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarMensaje("Seleccione un servicio para modificar");
            return;
        }

        btnGuardar.setVisible(true);
        btnEliminar.setVisible(false);
        btnModificar.setDisable(true);

        editable();

        mostrarMensaje(
                "Haga doble clic en una celda, edite el valor y presione Enter. "
                        + "Luego presione Guardar."
        );
    }


    // Elimina el servicio seleccionado
    @FXML
    private void onEliminar() {

        Servicio servicioSeleccionado =
                tableCliente.getSelectionModel().getSelectedItem();

        if (servicioSeleccionado == null) {
            mostrarMensaje("Seleccione un servicio para eliminar");
            return;
        }

        try {

            repositorio.eliminar(servicioSeleccionado.getIdServicio());

            servicios.remove(servicioSeleccionado);

            tableCliente.getSelectionModel().clearSelection();

            mostrarMensaje("¡Servicio eliminado correctamente!");

        } catch (SQLException e) {

            mostrarMensaje("Error al eliminar: " + e.getMessage());
        }
    }


    // Finaliza la edición de la tabla
    @FXML
    private void onGuardar() {

        try {

            for (Servicio servicio : servicios) {
                repositorio.modificar(servicio);
            }

        } catch (SQLException e) {

            mostrarMensaje("Error al guardar los cambios: " + e.getMessage());
            return;
        }

        tableCliente.setEditable(false);
        tableCliente.refresh();

        btnGuardar.setVisible(false);
        btnEliminar.setVisible(true);
        btnModificar.setDisable(false);

        mostrarMensaje("Edición finalizada correctamente");
    }


    // Muestra la agenda
    @FXML
    private void onVerAgenda() {

        vBoxDatosServicio.setVisible(false);
        vBoxDatosCliente.setVisible(false);

        tableCliente.setVisible(true);

        btnGrabar.setVisible(false);
        btnVerAgenda.setVisible(false);
        btnAgendar.setVisible(true);

        btnEliminar.setVisible(true);
        btnModificar.setVisible(true);

        mostrarTabla();
    }


    // Muestra mensajes en la interfaz
    private void mostrarMensaje(String mensaje) {

        lblMensaje.setText(mensaje);
    }


    // Mantiene vinculada la lista de servicios con la tabla
    private void mostrarTabla() {

        tableCliente.setItems(servicios);
        tableCliente.refresh();
    }


    // Configura las columnas que pueden editarse
    private void editable() {

        tableCliente.setEditable(true);

        // Edición del RUT
        colRut.setEditable(true);
        colRut.setCellFactory(
                TextFieldTableCell.forTableColumn()
        );

        colRut.setOnEditCommit(event -> {

            Servicio fila = event.getRowValue();

            try {

                fila.getCliente().setRut(event.getNewValue());

            } catch (IllegalArgumentException e) {

                mostrarMensaje("Error: " + e.getMessage());
                tableCliente.refresh();
            }
        });


        // Edición del nombre
        colNombre.setEditable(true);
        colNombre.setCellFactory(
                TextFieldTableCell.forTableColumn()
        );

        colNombre.setOnEditCommit(event -> {

            Servicio fila = event.getRowValue();

            try {

                fila.getCliente().setNombre(event.getNewValue());

            } catch (IllegalArgumentException e) {

                mostrarMensaje("Error: " + e.getMessage());
                tableCliente.refresh();
            }
        });


        // Edición del teléfono
        colTelefono.setEditable(true);
        colTelefono.setCellFactory(
                TextFieldTableCell.forTableColumn(
                        new IntegerStringConverter()
                )
        );

        colTelefono.setOnEditCommit(event -> {

            Servicio fila = event.getRowValue();

            try {

                fila.getCliente().setTelefono(event.getNewValue());

            } catch (IllegalArgumentException e) {

                mostrarMensaje("Error: " + e.getMessage());
                tableCliente.refresh();
            }
        });


        // Edición del estado
        colEstado.setEditable(true);
        colEstado.setCellFactory(
                ComboBoxTableCell.forTableColumn(
                        FXCollections.observableArrayList(
                                Servicio.Estado.values()
                        )
                )
        );

        colEstado.setOnEditCommit(event -> {

            Servicio fila = event.getRowValue();

            try {

                fila.setEstadoServicio(event.getNewValue());

            } catch (IllegalArgumentException e) {

                mostrarMensaje("Error: " + e.getMessage());
                tableCliente.refresh();
            }
        });


        // La columna de tipo de servicio NO se edita.
        colServicio.setEditable(false);


        // Edición de la fecha
        colFecha.setEditable(true);
        colFecha.setCellFactory(
                TextFieldTableCell.forTableColumn()
        );

        colFecha.setOnEditCommit(event -> {

            Servicio fila = event.getRowValue();

            try {

                fila.setFecha(event.getNewValue());

            } catch (IllegalArgumentException e) {

                mostrarMensaje("Error: " + e.getMessage());
                tableCliente.refresh();
            }
        });


        // Edición de la hora
        colHora.setEditable(true);
        colHora.setCellFactory(
                TextFieldTableCell.forTableColumn()
        );

        colHora.setOnEditCommit(event -> {

            Servicio fila = event.getRowValue();

            try {

                fila.setHora(event.getNewValue());

            } catch (IllegalArgumentException e) {

                mostrarMensaje("Error: " + e.getMessage());
                tableCliente.refresh();
            }
        });
    }


    // Construye el objeto Cliente y el tipo de Servicio seleccionado
    private Servicio crear() {

        String servicio = cmbServicio.getValue();

        if (servicio == null || servicio.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Seleccione un tipo de servicio"
            );
        }

        String rut = txtIngreseRut.getText();
        String nombre = txtIngreseNombre.getText();
        String telefonoTexto = txtIngreseNum.getText();
        String fecha = txtFecha.getText();
        String hora = txtHora.getText();
        //Agregue validaciones para formato
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese el RUT");
        } else if (!rut.trim().matches("\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]")) {
            throw new IllegalArgumentException("El rut solo puede ser formato 11.111.111-1");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese el nombre del cliente");
        }
        //Agregue restricciones
        if (telefonoTexto == null || telefonoTexto.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese el teléfono del cliente");
        }else if (telefonoTexto.trim().length() !=9){
            throw new IllegalArgumentException("El numero debe contener 9 digitos");
        }
        //Agregue validaciones en formato Date
        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese la fecha del servicio");
        }
        try {
            DateTimeFormatter entrada = DateTimeFormatter.ofPattern("dd/MM/uuuu");
            DateTimeFormatter salida = DateTimeFormatter.ofPattern("uuuu-MM-dd");
            fecha = LocalDate.parse(fecha.trim(), entrada).format(salida);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La fecha debe tener formato dd/MM/yyyy");
        }

        //Se agregaron validaciones en localTime
        if (hora == null || hora.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese la hora del servicio");
        }
        try {
            DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime horaValida = LocalTime.parse(hora.trim(), formatoHora);
            hora = horaValida.format(formatoHora);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("La hora deber formato ej: 14:30");
        }

        int telefono = Integer.parseInt(telefonoTexto.trim());

        Cliente cliente = new Cliente(
                rut,
                nombre,
                telefono
        );

        // Genera un identificador único para cada servicio.
        String idServicio = "SRV-" +
                UUID.randomUUID().toString().toUpperCase();


        if (servicio.equals("Corte de pelo")) {

            CortePelo.TipoCorte tipoCorte = cmbTipoCorte.getValue();

            boolean peinadoEspecial =
                    chkPeinadoEspecial.isSelected();

            return new CortePelo(
                    idServicio,
                    fecha,
                    hora,
                    Servicio.Estado.agendado,
                    cliente,
                    tipoCorte,
                    peinadoEspecial
            );

        } else if (servicio.equals("Tinturado")) {

            Tinturado.LargoCabello largoCabello =
                    cmbTipoLargo.getValue();

            boolean decoloracion =
                    chkDecoloracion.isSelected();

            return new Tinturado(
                    idServicio,
                    fecha,
                    hora,
                    Servicio.Estado.agendado,
                    cliente,
                    largoCabello,
                    decoloracion
            );
        }

        throw new IllegalArgumentException(
                "El tipo de servicio seleccionado no es válido"
        );
    }


    // Limpia los campos después de registrar un servicio
    private void limpiarFormulario() {

        txtIngreseRut.clear();
        txtIngreseNombre.clear();
        txtIngreseNum.clear();
        txtFecha.clear();
        txtHora.clear();

        cmbServicio.getSelectionModel().clearSelection();
        cmbTipoCorte.getSelectionModel().clearSelection();
        cmbTipoLargo.getSelectionModel().clearSelection();



        chkPeinadoEspecial.setSelected(false);
        chkDecoloracion.setSelected(false);


        setVisibilidad();
    }
}