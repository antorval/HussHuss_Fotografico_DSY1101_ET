package com.example.examen_transversal_dsy.Controller;

import com.example.examen_transversal_dsy.Dao.EstudioException;
import com.example.examen_transversal_dsy.Dao.SesionRepository;
import com.example.examen_transversal_dsy.Dao.SesionesDao;
import com.example.examen_transversal_dsy.Model.SesionEvento;
import com.example.examen_transversal_dsy.Model.SesionFotografica;
import com.example.examen_transversal_dsy.Model.SesionProductos;
import com.example.examen_transversal_dsy.Model.SesionRetrato;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

import java.sql.Date;

public class SesionesController {

    @FXML
    private ComboBox<String> cmbTipo;

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtFecha;

    @FXML
    private TextField txtDescripcion;

    @FXML
    private ComboBox<String> cmbCliente;

    @FXML
    private ComboBox<String> cmbLugar;

    @FXML
    private ComboBox<String> cmbEstado;

    @FXML
    private VBox pnlRetrato;

    @FXML
    private Spinner<Integer> spnPersonas;

    @FXML
    private Spinner<Integer> spnFotosRetrato;

    @FXML
    private VBox pnlProductos;

    @FXML
    private Spinner<Integer> spnProductos;

    @FXML
    private ComboBox<String> cmbFondo;

    @FXML
    private VBox pnlEvento;

    @FXML
    private Spinner<Integer> spnFotografos;

    @FXML
    private ComboBox<String> cmbCobertura;

    @FXML
    private Spinner<Integer> spnHoras;

    @FXML
    private Spinner<Integer> spnFotosEvento;

    @FXML
    private Label lblValor;

    @FXML
    private TableView<SesionFotografica> tablaSesiones;

    @FXML
    private TableColumn<SesionFotografica, String> colCodigo;

    @FXML
    private TableColumn<SesionFotografica, String> colTipo;

    @FXML
    private TableColumn<SesionFotografica, String> colDescripcion;

    @FXML
    private TableColumn<SesionFotografica, Date> colFecha;

    @FXML
    private TableColumn<SesionFotografica, String> colCliente;

    @FXML
    private TableColumn<SesionFotografica, String> colLugar;

    @FXML
    private TableColumn<SesionFotografica, String> colEstado;

    @FXML
    private TableColumn<SesionFotografica, Integer> colValor;

    @FXML
    private Label lblEstadoApp;

    private SesionRepository repositorio = new SesionRepository(new SesionesDao());
    private final ObservableList<SesionFotografica> listaSesiones = FXCollections.observableArrayList();

    public void setRepositorio(SesionRepository repositorio) {
        this.repositorio = repositorio;
        cargarSesiones();
    }

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Evento", "Productos", "Retrato");
        cmbLugar.getItems().addAll("Estudio", "Interior", "Exterior");
        cmbCliente.getItems().addAll("Empresa", "Individual");
        cmbEstado.getItems().addAll("Pendiente", "Confirmada", "Realizada", "Cancelada");

        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colDescripcion.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getDescripcion()));
        colFecha.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getFechaRegistro()));
        colCliente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCliente()));
        colLugar.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getLugar()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colValor.setCellValueFactory(cellData -> {
            SesionFotografica sesion = cellData.getValue();
            return new SimpleObjectProperty<>(sesion != null ? sesion.calcularValor() : null);
        });
        colTipo.setCellValueFactory(cellData -> {
            SesionFotografica sesion = cellData.getValue();
            String tipo = "";
            if (sesion instanceof SesionEvento) {
                tipo = "Sesion Evento";
            } else if (sesion instanceof SesionProductos) {
                tipo = "Sesion Productos";
            } else if (sesion instanceof SesionRetrato) {
                tipo = "Sesion Retrato";
            }
            return new SimpleStringProperty(tipo);
        });

        tablaSesiones.setItems(listaSesiones);
        tablaSesiones.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        seleccionarSesion(seleccionado);
                    }
                });
        cargarSesiones();
    }

    public ObservableList<SesionFotografica> getSesionFotografica() {
        return listaSesiones;
    }

    public void cargarSesiones() {
        if (repositorio == null) {
            return;
        }
        try {
            listaSesiones.setAll(repositorio.obtenerTodas());
            lblEstadoApp.setText("Sesiones cargadas: " + listaSesiones.size());
        } catch (EstudioException e) {
            mostrarError("No fue posible cargar las sesiones. Revisa MySQL y la conexión.", e);
        }
    }

    @FXML
    private void guardarSesion() {
        try {
            String tipo = cmbTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarError("Debes seleccionar un tipo de sesión.", new Exception("Tipo no seleccionado"));
                return;
            }

            String codigo = txtCodigo.getText().trim();
            if (codigo.isEmpty()) {
                codigo = repositorio.obtenerSiguienteCodigo();
            }
            String descripcion = txtDescripcion.getText();
            Date fecha = txtFecha.getText().isEmpty()
                    ? new Date(System.currentTimeMillis())
                    : Date.valueOf(txtFecha.getText());
            String cliente = cmbCliente.getValue();
            String lugar = cmbLugar.getValue();
            String estado = cmbEstado.getValue();
            int costoBase = 20000;

            if (tipo.equals("Evento")) {
                int fotografos = spnFotografos.getValue();
                String cobertura = cmbCobertura.getValue();
                int horas = spnHoras.getValue();
                int fotosEvento = spnFotosEvento.getValue();

                SesionEvento evento = new SesionEvento(
                        codigo, descripcion, fecha, estado, cliente, lugar, costoBase,
                        fotografos, cobertura, horas, fotosEvento
                );
                repositorio.guardar(evento);

            } else if (tipo.equals("Productos")) {
                int productos = spnProductos.getValue();
                String fondo = cmbFondo.getValue();

                SesionProductos sesionProductos = new SesionProductos(
                        codigo, descripcion, fecha, estado, cliente, lugar, costoBase,
                        productos, fondo
                );
                repositorio.guardar(sesionProductos);

            } else if (tipo.equals("Retrato")) {
                int personas = spnPersonas.getValue();
                int fotosRetrato = spnFotosRetrato.getValue();

                SesionRetrato retrato = new SesionRetrato(
                        codigo, descripcion, fecha, estado, cliente, lugar, costoBase,
                        personas, fotosRetrato
                );
                repositorio.guardar(retrato);
            }

            cargarSesiones();
            lblEstadoApp.setText("Sesión guardada correctamente.");

        } catch (EstudioException e) {
            mostrarError("Error al guardar la sesión en la base de datos.", e);
        } catch (IllegalArgumentException e) {
            mostrarError("Formato de fecha inválido. Usa el formato AAAA-MM-DD.", e);
        }
    }

    @FXML
    private void eliminarSesion() {
        SesionFotografica seleccionado = tablaSesiones.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona una Sesión");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar la sesión " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Esta acción quitará el registro de la lista actual.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == ButtonType.OK)
                .ifPresent(respuesta -> {
                    try {
                        repositorio.eliminar(seleccionado.getCodigo());
                        cargarSesiones();
                        limpiar();
                        lblEstadoApp.setText("Sesión eliminada correctamente.");
                    } catch (Exception e) {
                        mostrarError("No se pudo eliminar la sesión.", e);
                    }
                });
    }

    @FXML
    private void limpiar() {
        txtCodigo.clear();
        txtFecha.clear();
        txtDescripcion.clear();

        cmbTipo.setValue(null);
        cmbCliente.setValue(null);
        cmbLugar.setValue(null);
        cmbEstado.setValue(null);
        cmbFondo.setValue(null);
        cmbCobertura.setValue(null);
    }

    @FXML
    private void seleccionarSesion(SesionFotografica s) {
        txtCodigo.setText(s.getCodigo());
        txtFecha.setText(s.getFechaRegistro().toString());
        txtDescripcion.setText(s.getDescripcion());
        cmbCliente.setValue(s.getCliente());
        cmbLugar.setValue(s.getLugar());
        cmbEstado.setValue(s.getEstado());

        if (s instanceof SesionRetrato retrato) {
            cmbTipo.setValue("Retrato");
            spnPersonas.getValueFactory().setValue(retrato.getParticipantes());
            spnFotosRetrato.getValueFactory().setValue(retrato.getCantFotosEditadas());
        } else if (s instanceof SesionProductos productos) {
            cmbTipo.setValue("Productos");
            spnProductos.getValueFactory().setValue(productos.getProdFotografiados());
            cmbFondo.setValue(productos.getFondosUtilizados());
        } else if (s instanceof SesionEvento evento) {
            cmbTipo.setValue("Evento");
            spnFotografos.getValueFactory().setValue(evento.getCantFotografos());
            cmbCobertura.setValue(evento.getCobertura());
            spnHoras.getValueFactory().setValue(evento.getHoras());
            spnFotosEvento.getValueFactory().setValue(evento.getCantFotosEditadas());
        }
    }

    @FXML
    private void actualizarSesion() throws EstudioException {
        String codigo = txtCodigo.getText();
        String descripcion = txtDescripcion.getText();
        Date fecha = Date.valueOf(txtFecha.getText());
        String cliente = cmbCliente.getValue();
        String lugar = cmbLugar.getValue();
        String estado = cmbEstado.getValue();
        int costoBase = 20000;

        if (cmbTipo.getValue().equals("Evento")) {
            int fotografos = spnFotografos.getValue();
            String cobertura = cmbCobertura.getValue();
            int horas = spnHoras.getValue();
            int fotosEvento = spnFotosEvento.getValue();
            SesionEvento e = new SesionEvento(codigo, descripcion, fecha, estado, cliente, lugar, costoBase, fotografos, cobertura, horas, fotosEvento);
            repositorio.actualizar(e);
        } else if (cmbTipo.getValue().equals("Productos")) {
            int productos = spnProductos.getValue();
            String fondo = cmbFondo.getValue();
            SesionProductos p = new SesionProductos(codigo, descripcion, fecha, estado, cliente, lugar, costoBase, productos, fondo);
            repositorio.actualizar(p);
        } else {
            int personas = spnPersonas.getValue();
            int fotosRetrato = spnFotosRetrato.getValue();
            SesionRetrato r = new SesionRetrato(codigo, descripcion, fecha, estado, cliente, lugar, costoBase, personas, fotosRetrato);
            repositorio.actualizar(r);
        }
        cargarSesiones();
        limpiar();
    }

    @FXML
    private void calcularValor() {
        try {
            String tipo = cmbTipo.getValue();
            if (tipo == null || tipo.isEmpty()) {
                mostrarError("Debes seleccionar un tipo de sesión para calcular el valor.", new Exception("Tipo no seleccionado"));
                return;
            }

            int valorTotal = 0;

            if (tipo.equals("Retrato")) {
                int personas = spnPersonas.getValue();
                int fotosEditadas = spnFotosRetrato.getValue();
                valorTotal = 18000 + (personas * 4000) + (fotosEditadas * 1000);

            } else if (tipo.equals("Productos")) {
                int productos = spnProductos.getValue();
                String fondo = cmbFondo.getValue();
                valorTotal = 20000 + (productos * 1500);
                if ("Ambientado".equalsIgnoreCase(fondo)) {
                    valorTotal += 10000;
                }

            } else if (tipo.equals("Evento")) {
                int horas = spnHoras.getValue();
                int fotosEditadas = spnFotosEvento.getValue();
                valorTotal = 25000 + (horas * 20000) + (fotosEditadas * 500);
            }

            lblValor.setText("$" + valorTotal);

        } catch (Exception e) {
            mostrarError("Completa los datos de la sesión antes de calcular el valor.", e);
        }
    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(mensaje + "\nDetalle: " + e.getMessage());
        alert.showAndWait();
    }
}