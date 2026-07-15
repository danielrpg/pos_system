package com.tubase.ventasapp.view;

import com.tubase.ventasapp.model.Articulo;
import com.tubase.ventasapp.viewmodel.ArticuloViewModel;
import jakarta.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.StringConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;

/**
 * Controlador de Vista para {@code ArticuloView.fxml}.
 *
 * <h3>Responsabilidad única</h3>
 * <p>Este controlador <b>sólo</b> realiza los enlaces (bindings) entre los
 * controles FXML y las propiedades observables del {@link ArticuloViewModel},
 * y delega todas las acciones al ViewModel. No contiene lógica de negocio.</p>
 *
 * <p>Guice lo instancia y le inyecta el ViewModel vía constructor.</p>
 */
public class ArticuloViewController implements Initializable {

    private static final Logger log = LoggerFactory.getLogger(ArticuloViewController.class);

    // ─────────────────────────────────────────────────────────────────────────
    //  ViewModel (inyectado por Guice)
    // ─────────────────────────────────────────────────────────────────────────

    private final ArticuloViewModel viewModel;

    @Inject
    public ArticuloViewController(ArticuloViewModel viewModel) {
        this.viewModel = viewModel;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Controles FXML – TableView
    // ─────────────────────────────────────────────────────────────────────────

    @FXML private TableView<Articulo>           tablaArticulos;
    @FXML private TableColumn<Articulo, String>  colCodigo;
    @FXML private TableColumn<Articulo, String>  colNombre;
    @FXML private TableColumn<Articulo, BigDecimal> colPrecio;
    @FXML private TableColumn<Articulo, Integer> colStock;
    @FXML private TableColumn<Articulo, Boolean> colEstado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Controles FXML – Barra de herramientas
    // ─────────────────────────────────────────────────────────────────────────

    @FXML private TextField  txtBuscar;
    @FXML private Button     btnNuevo;
    @FXML private Button     btnGuardar;
    @FXML private Button     btnEliminar;
    @FXML private Button     btnCancelar;

    // ─────────────────────────────────────────────────────────────────────────
    //  Controles FXML – Formulario de detalle
    // ─────────────────────────────────────────────────────────────────────────

    @FXML private TextField  txtCodigo;
    @FXML private TextField  txtNombre;
    @FXML private TextArea   txtDescripcion;
    @FXML private TextField  txtPrecioVenta;
    @FXML private TextField  txtStock;
    @FXML private CheckBox   chkEstado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Barra de estado
    // ─────────────────────────────────────────────────────────────────────────

    @FXML private Label      lblEstado;
    @FXML private ProgressIndicator progressIndicator;

    // ─────────────────────────────────────────────────────────────────────────
    //  initialize()
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        log.debug("initialize() – configurando bindings…");

        configurarColumnas();
        configurarTabla();
        configurarFormulario();
        configurarBotones();
        configurarBusqueda();
        configurarEstado();

        // Carga inicial de datos
        viewModel.loadAll();

        log.debug("initialize() completado.");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Configuración de columnas
    // ─────────────────────────────────────────────────────────────────────────

    private void configurarColumnas() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precioVenta"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        // Renderizado personalizado para la columna Precio
        colPrecio.setCellFactory(_ -> new TableCell<>() {
            @Override
            protected void updateItem(BigDecimal item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : "S/ " + item.toPlainString());
            }
        });

        // Renderizado personalizado para la columna Estado
        colEstado.setCellFactory(_ -> new TableCell<>() {
            @Override
            protected void updateItem(Boolean item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText(item ? "✔ Activo" : "✘ Inactivo");
                    setStyle(item ? "-fx-text-fill: #2ecc71;" : "-fx-text-fill: #e74c3c;");
                }
            }
        });
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Configuración del TableView
    // ─────────────────────────────────────────────────────────────────────────

    private void configurarTabla() {
        // Enlazar la lista del ViewModel a la tabla
        tablaArticulos.setItems(viewModel.articulosProperty());

        // Sincronizar el comparador del TableView con el SortedList del ViewModel
        viewModel.articulosProperty().comparatorProperty()
                .bind(tablaArticulos.comparatorProperty());

        // Propagar la selección de la tabla al ViewModel (bidireccional)
        tablaArticulos.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> viewModel.selectedArticuloProperty().set(newSel)
        );

        // Placeholder para tabla vacía
        tablaArticulos.setPlaceholder(new Label("No hay artículos para mostrar."));

        // Ancho mínimo de columnas
        tablaArticulos.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Configuración del formulario
    // ─────────────────────────────────────────────────────────────────────────

    private void configurarFormulario() {
        // Enlace bidireccional entre TextField y propiedades del ViewModel
        txtCodigo.textProperty().bindBidirectional(viewModel.codigoProperty());
        txtNombre.textProperty().bindBidirectional(viewModel.nombreProperty());
        txtDescripcion.textProperty().bindBidirectional(viewModel.descripcionProperty());
        txtPrecioVenta.textProperty().bindBidirectional(viewModel.precioVentaProperty());

        // Stock – requiere conversión Integer ↔ String
        txtStock.textProperty().bindBidirectional(
                viewModel.stockProperty(),
                new StringConverter<>() {
                    @Override public String toString(Number n)    { return n != null ? n.toString() : "0"; }
                    @Override public Number fromString(String s) {
                        try { return Integer.parseInt(s.trim()); }
                        catch (NumberFormatException e) { return 0; }
                    }
                });

        chkEstado.selectedProperty().bindBidirectional(viewModel.estadoProperty());

        // Deshabilitar formulario cuando no hay selección ni modo nuevo
        boolean[] editable = { false };
        viewModel.selectedArticuloProperty().addListener((o, oldV, newV) ->
                setFormularioEditable(newV != null || viewModel.modoNuevoProperty().get()));
        viewModel.modoNuevoProperty().addListener((o, oldV, newV) ->
                setFormularioEditable(newV));
    }

    private void setFormularioEditable(boolean editable) {
        txtCodigo.setEditable(editable);
        txtNombre.setEditable(editable);
        txtDescripcion.setEditable(editable);
        txtPrecioVenta.setEditable(editable);
        txtStock.setEditable(editable);
        chkEstado.setDisable(!editable);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Configuración de botones
    // ─────────────────────────────────────────────────────────────────────────

    private void configurarBotones() {
        // Guardar y Eliminar requieren que haya algo seleccionado o modo nuevo
        btnGuardar.disableProperty().bind(
                viewModel.selectedArticuloProperty().isNull()
                        .and(viewModel.modoNuevoProperty().not())
                        .or(viewModel.cargandoProperty())
        );

        btnEliminar.disableProperty().bind(
                viewModel.selectedArticuloProperty().isNull()
                        .or(viewModel.cargandoProperty())
        );

        btnCancelar.disableProperty().bind(
                viewModel.selectedArticuloProperty().isNull()
                        .and(viewModel.modoNuevoProperty().not())
        );

        btnNuevo.disableProperty().bind(viewModel.cargandoProperty());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Configuración del campo de búsqueda
    // ─────────────────────────────────────────────────────────────────────────

    private void configurarBusqueda() {
        txtBuscar.textProperty().bindBidirectional(viewModel.filtroBusquedaProperty());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Configuración de barra de estado
    // ─────────────────────────────────────────────────────────────────────────

    private void configurarEstado() {
        lblEstado.textProperty().bind(viewModel.mensajeEstadoProperty());
        progressIndicator.visibleProperty().bind(viewModel.cargandoProperty());
        progressIndicator.managedProperty().bind(viewModel.cargandoProperty());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Manejadores de eventos de botones (llamados desde FXML)
    // ─────────────────────────────────────────────────────────────────────────

    @FXML
    private void onNuevo() {
        viewModel.prepararNuevo();
        txtCodigo.requestFocus();
    }

    @FXML
    private void onGuardar() {
        boolean ok = viewModel.save();
        if (!ok) {
            // El mensaje ya fue establecido por el ViewModel
            mostrarAlerta(Alert.AlertType.WARNING,
                          "Validación", viewModel.mensajeEstadoProperty().get());
        }
    }

    @FXML
    private void onEliminar() {
        Articulo sel = viewModel.selectedArticuloProperty().get();
        if (sel == null) return;

        Optional<ButtonType> result = mostrarConfirmacion(
                "Eliminar artículo",
                "¿Desea eliminar el artículo '" + sel.getNombre() + "'?");

        if (result.isPresent() && result.get() == ButtonType.OK) {
            viewModel.delete();
        }
    }

    @FXML
    private void onCancelar() {
        tablaArticulos.getSelectionModel().clearSelection();
        viewModel.selectedArticuloProperty().set(null);
        viewModel.modoNuevoProperty().set(false);
        viewModel.mensajeEstadoProperty().set("Operación cancelada.");
    }

    @FXML
    private void onRefrescar() {
        viewModel.loadAll();
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Utilidades de diálogo
    // ─────────────────────────────────────────────────────────────────────────

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String contenido) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);
        alert.showAndWait();
    }

    private Optional<ButtonType> mostrarConfirmacion(String titulo, String contenido) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(contenido);
        return alert.showAndWait();
    }
}
