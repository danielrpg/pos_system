package com.tubase.ventasapp;

import com.google.inject.Guice;
import com.google.inject.Injector;
import com.tubase.ventasapp.util.AppModule;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.net.URL;
import java.util.Objects;

/**
 * Clase principal de la aplicación JavaFX.
 * <p>
 * Inicializa el contenedor de inyección de dependencias (Guice) y carga la
 * vista principal de la aplicación.
 * </p>
 *
 * <p><b>Para ejecutar desde Maven:</b></p>
 * <pre>mvn javafx:run</pre>
 *
 * <p><b>Para generar el fat JAR:</b></p>
 * <pre>mvn package → java -jar target/ventasapp-fat.jar</pre>
 */
public class VentasApp extends Application {

    private static final Logger log = LoggerFactory.getLogger(VentasApp.class);

    /** Inyector Guice compartido; accesible para la fábrica de controladores. */
    private static Injector injector;

    // ─────────────────────────────────────────────────────────────────────────
    //  Punto de entrada
    // ─────────────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        launch(args);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Ciclo de vida de Application
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public void init() {
        log.info("Inicializando contenedor de inyección de dependencias (Guice)…");
        injector = Guice.createInjector(new AppModule());
        log.info("Guice inicializado correctamente.");
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        log.info("Arrancando la interfaz gráfica…");

        URL fxmlUrl = getClass().getResource(
                "/com/tubase/ventasapp/view/MainView.fxml");

        if (fxmlUrl == null) {
            throw new IllegalStateException("No se encontró MainView.fxml en el classpath.");
        }

        FXMLLoader loader = new FXMLLoader(fxmlUrl);

        // Usamos la fábrica de Guice para inyectar dependencias en los
        // controladores de vista
        loader.setControllerFactory(injector::getInstance);

        Scene scene = new Scene(loader.load(), 1280, 768);

        // Aplicar hoja de estilos global
        URL cssUrl = getClass().getResource(
                "/com/tubase/ventasapp/css/global.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }

        // Icono de la aplicación (opcional)
        try {
            URL iconUrl = getClass().getResource("/com/tubase/ventasapp/images/icon.png");
            if (iconUrl != null) {
                primaryStage.getIcons().add(new Image(iconUrl.toExternalForm()));
            }
        } catch (Exception e) {
            log.warn("No se pudo cargar el ícono de la aplicación: {}", e.getMessage());
        }

        primaryStage.setTitle("Sistema de Ventas e Inventario");
        primaryStage.setMinWidth(900);
        primaryStage.setMinHeight(600);
        primaryStage.setScene(scene);
        primaryStage.show();

        log.info("Aplicación iniciada exitosamente.");
    }

    @Override
    public void stop() {
        log.info("Cerrando la aplicación…");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Acceso al inyector (para usos avanzados desde controladores)
    // ─────────────────────────────────────────────────────────────────────────

    public static Injector getInjector() {
        Objects.requireNonNull(injector, "El inyector Guice aún no ha sido inicializado.");
        return injector;
    }
}
