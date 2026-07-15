package com.tubase.ventasapp.util;

import com.google.inject.AbstractModule;
import com.tubase.ventasapp.service.ArticuloService;
import com.tubase.ventasapp.service.impl.ArticuloServiceImpl;

/**
 * Módulo de configuración de Google Guice.
 *
 * <p>Define los enlaces (bindings) entre interfaces y sus implementaciones
 * concretas. Para cambiar de una implementación mock a una real (JDBC, JPA,
 * etc.), basta con modificar el {@code bind(...).to(...)} correspondiente.</p>
 *
 * <h3>Agregar nuevos servicios</h3>
 * <pre>
 * bind(VentaService.class).to(VentaServiceImpl.class);
 * bind(PersonaService.class).to(PersonaServiceImpl.class);
 * </pre>
 */
public class AppModule extends AbstractModule {

    @Override
    protected void configure() {
        // ── Servicios ─────────────────────────────────────────────────────────
        // Actualmente apunta a la implementación mock (en memoria).
        // Para producción, reemplaza ArticuloServiceImpl con la implementación JDBC:
        //   bind(ArticuloService.class).to(ArticuloServiceJdbcImpl.class);
        bind(ArticuloService.class).to(ArticuloServiceImpl.class).asEagerSingleton();

        // ── Utilidades ────────────────────────────────────────────────────────
        // bind(DatabaseManager.class).asEagerSingleton();
    }
}
