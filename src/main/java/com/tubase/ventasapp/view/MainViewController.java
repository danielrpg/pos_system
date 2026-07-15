package com.tubase.ventasapp.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.inject.Inject;
import com.tubase.ventasapp.VentasApp;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;

/**
 * Controlador de la vista principal ({@code MainView.fxml}).
 *
 * <p>Gestiona la navegación entre módulos cargando las vistas secundarias
 * dinámicamente dentro del panel central ({@code contentArea}).</p>
 */
public class MainViewController implements Initializable {

    private static final Logger log = LoggerFactory.getLogger(MainViewController.class);
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // ─────────────────────────────────────────────────────────────────────────
    //  Controles FXML
    // ─────────────────────────────────────────────────────────────────────────

    @FXML private BorderPane   rootPane;
    @FXML private StackPane    contentArea;
    @FXML private Label        lblUsuario;
    @FXML private Label        lblFecha;

    // Botones del menú lateral
    @FXML private Button btnArticulos;
    @FXML private Button btnCategorias;
    @FXML private Button btnVentas;
    @FXML private Button btnIngresos;
    @FXML private Button btnClientes;
    @FXML private Button btnUsuarios;
    @FXML private Button btnReportes;

    // ─────────────────────────────────────────────────────────────────────────
    //  initialize()
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        lblFecha.setText(LocalDateTime.now().format(FMT));
        lblUsuario.setText("Administrador");  // TODO: enlazar al usuario en sesión
        // Carga el módulo de artículos por defecto
        navegarA("ArticuloView.fxml", btnArticulos);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Manejadores de botones de navegación (llamados desde FXML)
    // ─────────────────────────────────────────────────────────────────────────

    @FXML private void onArticulos()   { navegarA("ArticuloView.fxml",  btnArticulos); }
    @FXML private void onCategorias()  { /* TODO */ }
    @FXML private void onVentas()      { /* TODO */ }
    @FXML private void onIngresos()    { /* TODO */ }
    @FXML private void onClientes()    { /* TODO */ }
    @FXML private void onUsuarios()    { /* TODO */ }
    @FXML private void onReportes()    { /* TODO */ }

    // ─────────────────────────────────────────────────────────────────────────
    //  Navegación dinámica
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Carga una vista FXML y la coloca en el área de contenido central.
     *
     * @param fxmlFile nombre del archivo FXML (en el classpath de vistas)
     * @param activeBtn botón que activó la navegación (para resaltarlo)
     */
    private void navegarA(String fxmlFile, Button activeBtn) {
        try {
            URL viewUrl = getClass().getResource(
                    "/com/tubase/ventasapp/view/" + fxmlFile);

            if (viewUrl == null) {
                log.warn("Vista no encontrada: {}", fxmlFile);
                return;
            }

            FXMLLoader loader = new FXMLLoader(viewUrl);
            loader.setControllerFactory(VentasApp.getInjector()::getInstance);

            javafx.scene.Node view = loader.load();
            contentArea.getChildren().setAll(view);

            // Resaltar botón activo en el menú lateral
            desactivarBotones();
            if (activeBtn != null) {
                activeBtn.getStyleClass().add("nav-btn-active");
            }

            log.debug("Navegando a: {}", fxmlFile);
        } catch (IOException e) {
            log.error("Error al cargar la vista '{}'", fxmlFile, e);
        }
    }

    private void desactivarBotones() {
        for (Button btn : new Button[]{ btnArticulos, btnCategorias, btnVentas,
                btnIngresos, btnClientes, btnUsuarios, btnReportes }) {
            if (btn != null) btn.getStyleClass().remove("nav-btn-active");
        }
    }
}
