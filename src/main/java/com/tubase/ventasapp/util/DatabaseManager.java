package com.tubase.ventasapp.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Gestor de conexión a base de datos.
 *
 * <p>Lee la configuración de {@code application.properties} y expone
 * conexiones JDBC. En la implementación actual utiliza <b>SQLite</b>
 * embebido, pero puede adaptarse a MySQL/PostgreSQL cambiando el driver
 * y la URL en {@code application.properties}.</p>
 *
 * <h3>Uso en implementaciones JDBC de servicio</h3>
 * <pre>
 * {@literal @}Inject
 * public ArticuloServiceJdbcImpl(DatabaseManager db) { ... }
 *
 * try (Connection conn = db.getConnection()) {
 *     // ejecutar PreparedStatement
 * }
 * </pre>
 */
public class DatabaseManager {

    private static final Logger log = LoggerFactory.getLogger(DatabaseManager.class);

    private final String jdbcUrl;
    private final String username;
    private final String password;

    public DatabaseManager() {
        Properties props = cargarPropiedades();
        this.jdbcUrl   = props.getProperty("db.url",      "jdbc:sqlite:ventasapp.db");
        this.username  = props.getProperty("db.username", "");
        this.password  = props.getProperty("db.password", "");
        log.info("DatabaseManager inicializado. URL: {}", jdbcUrl);
    }

    /**
     * Abre y retorna una nueva conexión JDBC.
     * El llamador es responsable de cerrarla (try-with-resources recomendado).
     *
     * @return conexión activa
     * @throws SQLException si el driver no está disponible o la URL es inválida
     */
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(jdbcUrl, username, password);
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Helpers
    // ─────────────────────────────────────────────────────────────────────────

    private Properties cargarPropiedades() {
        Properties props = new Properties();
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (is != null) {
                props.load(is);
            } else {
                log.warn("application.properties no encontrado; usando valores por defecto.");
            }
        } catch (IOException e) {
            log.error("Error al leer application.properties", e);
        }
        return props;
    }
}
