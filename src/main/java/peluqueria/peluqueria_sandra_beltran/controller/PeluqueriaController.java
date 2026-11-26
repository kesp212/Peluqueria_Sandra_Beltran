package peluqueria.peluqueria_sandra_beltran.controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import peluqueria.peluqueria_sandra_beltran.modelo.Cliente;
import peluqueria.peluqueria_sandra_beltran.modelo.CortePelo;
import peluqueria.peluqueria_sandra_beltran.modelo.Tinturado;

import java.util.List;

public class PeluqueriaController {
    @FXML private TextField txtIngreseNombre;
    @FXML private TextField txtIngreseRut;
    @FXML private TextField txtIngreseNum;
    @FXML private TextField txtIngreseMail;
    @FXML private ComboBox<String> cmbServicio;
    @FXML private ComboBox<CortePelo.TipoCorte> cmbTipoCorte;
    @FXML private ComboBox<Tinturado.LargoCabello> cmbTipoLargo;
    @FXML private CheckBox chkPeinadoEspecial;
    @FXML private CheckBox chkDecoloracion;
    @FXML private TableView<Cliente> tableCliente;
    @FXML private TableColumn<Cliente, Integer> colRut;
    @FXML private TableColumn<Cliente, String> colNombre;
    @FXML private TableColumn<Cliente, Integer> colTelefono;
    @FXML private TableColumn<Cliente, String> colServicio;
    @FXML private TableColumn<Cliente, String> colEstado;
    @FXML private TableColumn<Cliente, Double> colCosto;
    @FXML private Button btnEliminar;
    @FXML private Button btnModificar;
    @FXML private Button btnAgendar;
    @FXML private Button btnVerAgenda;
    @FXML private Button btnGrabar;


    @FXML
    private void initialize(){
    cmbServicio.setItems(FXCollections.observableArrayList("Corte de pelo", "Tintura"));
    cmbTipoCorte.setItems(FXCollections.observableArrayList(CortePelo.TipoCorte.values()));
    cmbTipoLargo.setItems(FXCollections.observableArrayList(Tinturado.LargoCabello.values()));
    btnEliminar.setVisible(false);
    btnModificar.setVisible(false);
    btnVerAgenda.setVisible(true);
    btnAgendar.setVisible(false);
    btnGrabar.setVisible(true);

    }
    @FXML
    private void onAgendar(){}

    @FXML
    private void onGrabar(){
    }

    @FXML
    private void onModificar(){}

    @FXML
    private void onEliminar(){}

    @FXML
    private List<Cliente> onVerAgenda(){
        return null;
    }
    private void mostrarMensaje(){

    }

}
