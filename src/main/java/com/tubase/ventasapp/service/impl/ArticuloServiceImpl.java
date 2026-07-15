package com.tubase.ventasapp.service.impl;

import com.tubase.ventasapp.model.Articulo;
import com.tubase.ventasapp.service.ArticuloService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

/**
 * Implementación <b>en memoria</b> (mock) de {@link ArticuloService}.
 *
 * <p>Usa un {@link HashMap} como almacén simulado con un generador de IDs
 * atómico. Permite ejecutar y probar la aplicación completa sin necesitar
 * una base de datos real.</p>
 *
 * <p>Para reemplazarla por la implementación real de JDBC/SQLite, basta con:</p>
 * <ol>
 *   <li>Crear {@code ArticuloServiceJdbcImpl implements ArticuloService}.</li>
 *   <li>Cambiar el enlace en {@link com.tubase.ventasapp.util.AppModule}.</li>
 * </ol>
 */
public class ArticuloServiceImpl implements ArticuloService {

    private static final Logger log = LoggerFactory.getLogger(ArticuloServiceImpl.class);

    /** Almacén en memoria: idArticulo → Articulo. */
    private final Map<Integer, Articulo> store = new LinkedHashMap<>();

    /** Generador de PKs auto-incremental. */
    private final AtomicInteger idSequence = new AtomicInteger(1);

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructor – carga datos de ejemplo
    // ─────────────────────────────────────────────────────────────────────────

    public ArticuloServiceImpl() {
        log.info("Inicializando ArticuloServiceImpl (mock en memoria) con datos de ejemplo…");
        seedData();
    }

    /** Inserta artículos de muestra para facilitar las pruebas visuales. */
    private void seedData() {
        save(new Articulo(null, 1, "ART-001", "Laptop Gamer Pro 15\"",
                "Laptop con RTX 4060, 16 GB RAM, SSD 512 GB",
                new BigDecimal("3499.99"), 12, null, true));

        save(new Articulo(null, 1, "ART-002", "Mouse Inalámbrico Ergonómico",
                "Mouse óptico 1600 DPI, receptor USB nano",
                new BigDecimal("89.90"), 50, null, true));

        save(new Articulo(null, 2, "ART-003", "Teclado Mecánico RGB",
                "Switches Cherry MX Red, retroiluminación RGB",
                new BigDecimal("349.00"), 30, null, true));

        save(new Articulo(null, 2, "ART-004", "Monitor 24\" Full HD 144Hz",
                "Panel IPS, 1ms respuesta, HDMI + DisplayPort",
                new BigDecimal("1199.00"), 8, null, true));

        save(new Articulo(null, 3, "ART-005", "Audífonos Bluetooth ANC",
                "Cancelación activa de ruido, 30h batería",
                new BigDecimal("459.90"), 25, null, true));

        save(new Articulo(null, 1, "ART-006", "Webcam Full HD 1080p",
                "Micrófono integrado, compatible con Teams/Zoom",
                new BigDecimal("199.00"), 40, null, false)); // Inactivo

        save(new Articulo(null, 3, "ART-007", "Hub USB-C 7 en 1",
                "HDMI 4K, USB 3.0 x3, SD, PD 100W",
                new BigDecimal("129.00"), 60, null, true));
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Implementación de ArticuloService
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public List<Articulo> findAll() {
        log.debug("findAll() → {} artículos", store.size());
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Articulo> findById(int id) {
        log.debug("findById({})", id);
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Articulo> findByNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) return findAll();
        String lower = nombre.toLowerCase(Locale.ROOT);
        return store.values().stream()
                .filter(a -> a.getNombre() != null &&
                             a.getNombre().toLowerCase(Locale.ROOT).contains(lower))
                .collect(Collectors.toList());
    }

    @Override
    public Articulo save(Articulo articulo) {
        Objects.requireNonNull(articulo, "El artículo no puede ser nulo.");

        if (articulo.getIdarticulo() == null) {
            // INSERT
            int newId = idSequence.getAndIncrement();
            articulo.setIdarticulo(newId);
            store.put(newId, articulo);
            log.info("INSERT artículo id={}, nombre='{}'", newId, articulo.getNombre());
        } else {
            // UPDATE
            if (!store.containsKey(articulo.getIdarticulo())) {
                throw new NoSuchElementException(
                        "No existe artículo con id=" + articulo.getIdarticulo());
            }
            store.put(articulo.getIdarticulo(), articulo);
            log.info("UPDATE artículo id={}, nombre='{}'",
                     articulo.getIdarticulo(), articulo.getNombre());
        }
        return articulo;
    }

    @Override
    public void deleteById(int id) {
        Articulo removed = store.remove(id);
        if (removed == null) {
            log.warn("deleteById({}) → no encontrado", id);
        } else {
            log.info("DELETE artículo id={}, nombre='{}'", id, removed.getNombre());
        }
    }

    @Override
    public long count() {
        return store.size();
    }
}
