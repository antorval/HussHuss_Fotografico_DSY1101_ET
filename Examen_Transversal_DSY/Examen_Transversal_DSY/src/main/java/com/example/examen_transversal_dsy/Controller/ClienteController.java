package com.example.examen_transversal_dsy.Controller;

import com.example.examen_transversal_dsy.Dao.ClienteDao;
import com.example.examen_transversal_dsy.Dao.ClienteRepository;
import com.example.examen_transversal_dsy.Dao.EstudioException;
import com.example.examen_transversal_dsy.Model.Cliente;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ClienteController {

    @FXML
    private TableView<Cliente> tablaClientes;
    @FXML
    private TableColumn<Cliente, String> colCodigo;
    @FXML
    private TableColumn<Cliente, String> colNombre;
    @FXML
    private TableColumn<Cliente, String> colRut;
    @FXML
    private TableColumn<Cliente, String> colTelefono;
    @FXML
    private TableColumn<Cliente, String> colCorreo;

    @FXML
    private TextField txtCodigo;
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtRut;
    @FXML
    private TextField txtTelefono;
    @FXML
    private TextField txtCorreo;
    @FXML
    private TextField txtBuscar;
    @FXML
    private Label lblEstado;

    private ClienteRepository repositorio = new ClienteRepository(new ClienteDao());
    private final ObservableList<Cliente> listaClientes = FXCollections.observableArrayList();

    public void setRepositorio(ClienteRepository repositorio) {
        this.repositorio = repositorio;
        cargarCliente();
    }

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigoCliente()));
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombreCliente()));
        colRut.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getRutCliente()));
        colTelefono.setCellValueFactory(c -> new SimpleStringProperty(String.valueOf(c.getValue().getTelefonoCliente())));
        colCorreo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCorreoCliente()));
        tablaClientes.setItems(listaClientes);
        tablaClientes.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionado) -> {
                    if (seleccionado != null) {
                        seleccionarCliente(seleccionado);
                    }
                });

        cargarCliente();
    }

    private void cargarCliente() {
        if (repositorio == null) {
            return;
        }
        try {
            listaClientes.setAll(repositorio.obtenerTodos());
            lblEstado.setText("Clientes cargados: " + listaClientes.size());
        } catch (EstudioException e) {
            mostrarError("No fue posible cargar con los clientes. Revisar MySQL y conexión", e);
        }
    }

    @FXML
    private void guardarCliente() {
        try {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String rut = txtRut.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (nombre.isBlank() || rut.isBlank() || telefono.isBlank() || correo.isBlank()) {
                mostrarAviso("Completa todos los datos del cliente.");
                return;
            }
            if (codigo.isEmpty()) {
                codigo = repositorio.obtenerSiguienteCodigo();
            }

            Cliente c = new Cliente(
                    codigo,
                    nombre,
                    Integer.parseInt(rut),
                    Integer.parseInt(telefono),
                    correo
            );
            repositorio.guardar(c);

            cargarCliente();
            limpiar();
            lblEstado.setText("Cliente guardado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAviso("El RUT (sin dígito verificador) y el teléfono deben ser solo números.");
        } catch (EstudioException e) {
            mostrarError(e.getMessage(), e);
        }
    }

    @FXML
    private void actualizarCliente() {
        if (txtCodigo.getText().isEmpty()) {
            mostrarAviso("Selecciona un cliente de la tabla y presionar seleccionar");
            return;
        }
        if (txtNombre.getText().isBlank() || txtCorreo.getText().isBlank()) {
            mostrarAviso("Completa el nombre y correo");
            return;
        }
        try {
            Cliente c = new Cliente(txtCodigo.getText(), txtNombre.getText(),
                    Integer.parseInt(txtRut.getText().trim()),
                    Integer.parseInt(txtTelefono.getText().trim()),
                    txtCorreo.getText());
            repositorio.actualizar(c);
            cargarCliente();
            limpiar();
            lblEstado.setText("Cliente actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAviso("El RUT (sin dígito verificador) y el teléfono deben ser solo números.");
        } catch (EstudioException e) {
            mostrarError(e.getMessage(), e);
        }
    }

    @FXML
    private void seleccionarCliente(Cliente c) {
        txtCodigo.setText(c.getCodigoCliente());
        txtNombre.setText(c.getNombreCliente());
        txtRut.setText(c.getRutCliente());
        txtTelefono.setText(String.valueOf(c.getTelefonoCliente()));
        txtCorreo.setText(c.getCorreoCliente());
    }

    @FXML
    private void seleccionarCliente() {
        Cliente c = tablaClientes.getSelectionModel().getSelectedItem();
        if (c == null) {
            mostrarAviso("Selecciona una fila de la tabla.");
            return;
        }
        seleccionarCliente(c);
    }

    @FXML
    private void eliminarCliente() {
        Cliente c = tablaClientes.getSelectionModel().getSelectedItem();
        if (c == null) {
            mostrarAviso("Selecciona una fila de la tabla antes de eliminar.");
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setHeaderText("¿Eliminar a " + c.getNombreCliente() + "?");
        confirmacion.showAndWait().filter(r -> r == ButtonType.OK).ifPresent(r -> {
            try {
                repositorio.eliminar(c.getCodigoCliente());
                cargarCliente();
                limpiar();
                lblEstado.setText("Cliente eliminado correctamente.");
            } catch (EstudioException e) {
                mostrarError(e.getMessage(), e);
            }
        });
    }

    @FXML
    private void buscarCliente() {
        String codigo = txtBuscar.getText().trim();
        if (codigo.isEmpty()) {
            mostrarAviso("Ingresa el código del cliente (ej. CL-0001).");
            return;
        }
        try {
            Cliente c = repositorio.buscarPorCodigo(codigo);
            if (c == null) {
                listaClientes.clear();
                lblEstado.setText("No existe un cliente con el código " + codigo + ".");
            } else {
                listaClientes.setAll(c);
                lblEstado.setText("Cliente encontrado.");
            }
        } catch (EstudioException e) {
            mostrarError(e.getMessage(), e);
        }
    }

    @FXML
    private void mostrarTodos() {
        txtBuscar.clear();
        cargarCliente();
    }

    @FXML
    private void limpiar() {
        txtCodigo.clear();
        txtNombre.clear();
        txtRut.clear();
        txtTelefono.clear();
        txtCorreo.clear();
    }

    private void mostrarAviso(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
        lblEstado.setText("Se produjo un error. Revisa la conexión.");
        e.printStackTrace();
    }
}