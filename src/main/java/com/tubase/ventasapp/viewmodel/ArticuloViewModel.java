package com.tubase.ventasapp.viewmodel;

import com.tubase.ventasapp.model.Articulo;
import com.tubase.ventasapp.service.ArticuloService;
import jakarta.inject.Inject;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

/**
 * ViewModel para la vista de gestión de {@link Articulo}.
 *
 * <h3>Responsabilidades</h3>
 * <ul>
 *   <li>Exponer propiedades observables que la Vista puede enlazar directamente.</li>
 *   <li>Delegar toda la lógica de negocio / acceso a datos al {@link ArticuloService}.</li>
 *   <li>Actualizar el estado de la UI (mensajes, modo edición, etc.) sin conocer
 *       ningún control JavaFX concreto.</li>
 * </ul>
 *
 * <h3>Flujo típico</h3>
 * <ol>
 *   <li>La vista llama a {@link #loadAll()} al inicializarse.</li>
 *   <li>El usuario selecciona una fila → la vista escribe en
 *       {@link #selectedArticuloProperty()} → el ViewModel relaja los campos
 *       de detalle automáticamente.</li>
 *   <li>El usuario edita los campos y pulsa "Guardar" → la vista llama a
 *       {@link #save()}.</li>
 * </ol>
 */
public class ArticuloViewModel {

    private static final Logger log = LoggerFactory.getLogger(ArticuloViewModel.class);

    // ─────────────────────────────────────────────────────────────────────────
    //  Dependencias (inyectadas por Guice)
    // ─────────────────────────────────────────────────────────────────────────

    private final ArticuloService articuloService;

    // ─────────────────────────────────────────────────────────────────────────
    //  Lista maestra y capas de filtrado/ordenación
    // ─────────────────────────────────────────────────────────────────────────

    /** Lista observable raíz con todos los artículos cargados del servicio. */
    private final ObservableList<Articulo> articulosMaster =
            FXCollections.observableArrayList();

    /**
     * Lista filtrada que reacciona automáticamente a {@link #filtroBusquedaProperty}.
     * Es la lista que se enlaza al {@code TableView}.
     */
    private final FilteredList<Articulo> articulosFiltrados =
            new FilteredList<>(articulosMaster, a -> true);

    /** Lista ordenable para que el TableView pueda reordenar columnas. */
    private final SortedList<Articulo> articulosOrdenados =
            new SortedList<>(articulosFiltrados);

    // ─────────────────────────────────────────────────────────────────────────
    //  Propiedades de selección y estado
    // ─────────────────────────────────────────────────────────────────────────

    private final ObjectProperty<Articulo> selectedArticulo =
            new SimpleObjectProperty<>();

    /** {@code true} cuando el formulario está en modo "Nuevo artículo". */
    private final BooleanProperty modoNuevo = new SimpleBooleanProperty(false);

    /** Mensaje de retroalimentación para la barra de estado o alertas. */
    private final StringProperty mensajeEstado = new SimpleStringProperty("");

    /** {@code true} mientras se ejecuta una operación asíncrona (guardado, etc.). */
    private final BooleanProperty cargando = new SimpleBooleanProperty(false);

    // ─────────────────────────────────────────────────────────────────────────
    //  Propiedades del formulario de edición de Articulo
    // ─────────────────────────────────────────────────────────────────────────

    private final IntegerProperty  idArticulo   = new SimpleIntegerProperty(0);
    private final StringProperty   codigo       = new SimpleStringProperty("");
    private final StringProperty   nombre       = new SimpleStringProperty("");
    private final StringProperty   descripcion  = new SimpleStringProperty("");
    private final StringProperty   precioVenta  = new SimpleStringProperty("0.00");
    private final IntegerProperty  stock        = new SimpleIntegerProperty(0);
    private final IntegerProperty  idcategoria  = new SimpleIntegerProperty(0);
    private final BooleanProperty  estado       = new SimpleBooleanProperty(true);

    /** Texto del cuadro de búsqueda; actualiza el filtro en tiempo real. */
    private final StringProperty   filtroBusqueda = new SimpleStringProperty("");

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructor
    // ─────────────────────────────────────────────────────────────────────────

    @Inject
    public ArticuloViewModel(ArticuloService articuloService) {
        this.articuloService = articuloService;
        initBindings();
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Inicialización interna
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Configura los listeners reactivos internos del ViewModel.
     */
    private void initBindings() {

        // Cuando el filtro de búsqueda cambia, actualiza el predicado de la lista
        filtroBusqueda.addListener((obs, oldVal, newVal) -> {
            if (newVal == null || newVal.isBlank()) {
                articulosFiltrados.setPredicate(a -> true);
            } else {
                String lower = newVal.toLowerCase();
                articulosFiltrados.setPredicate(a ->
                        (a.getNombre()  != null && a.getNombre().toLowerCase().contains(lower))  ||
                        (a.getCodigo()  != null && a.getCodigo().toLowerCase().contains(lower))  ||
                        (a.getDescripcion() != null && a.getDescripcion().toLowerCase().contains(lower))
                );
            }
        });

        // Cuando el artículo seleccionado cambia, poblar los campos del formulario
        selectedArticulo.addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                poblarFormulario(newSel);
                modoNuevo.set(false);
            }
        });
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Operaciones públicas (llamadas desde el Controlador de Vista)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Carga o recarga todos los artículos desde el servicio.
     * Debe llamarse en el hilo de la UI (o usar {@code Platform.runLater}).
     */
    public void loadAll() {
        log.debug("loadAll() iniciado");
        cargando.set(true);
        try {
            List<Articulo> lista = articuloService.findAll();
            articulosMaster.setAll(lista);
            mensajeEstado.set(lista.size() + " artículo(s) cargado(s).");
            log.info("loadAll() completado: {} artículos", lista.size());
        } catch (Exception e) {
            mensajeEstado.set("Error al cargar artículos: " + e.getMessage());
            log.error("Error en loadAll()", e);
        } finally {
            cargando.set(false);
        }
    }

    /**
     * Prepara el formulario para la creación de un artículo nuevo.
     */
    public void prepararNuevo() {
        limpiarFormulario();
        selectedArticulo.set(null);
        modoNuevo.set(true);
        mensajeEstado.set("Complete los datos del nuevo artículo.");
        log.debug("prepararNuevo()");
    }

    /**
     * Guarda el artículo actual (INSERT o UPDATE según corresponda).
     *
     * @return {@code true} si la operación fue exitosa
     */
    public boolean save() {
        if (!validar()) return false;

        try {
            Articulo articulo = construirArticuloDesdeFormulario();
            articuloService.save(articulo);

            // Refrescar la lista maestra
            loadAll();

            mensajeEstado.set("Artículo '" + articulo.getNombre() + "' guardado correctamente.");
            modoNuevo.set(false);
            log.info("save() exitoso para '{}'", articulo.getNombre());
            return true;

        } catch (Exception e) {
            mensajeEstado.set("Error al guardar: " + e.getMessage());
            log.error("Error en save()", e);
            return false;
        }
    }

    /**
     * Elimina el artículo actualmente seleccionado.
     *
     * @return {@code true} si la operación fue exitosa
     */
    public boolean delete() {
        Articulo sel = selectedArticulo.get();
        if (sel == null || sel.getIdarticulo() == null) {
            mensajeEstado.set("Seleccione un artículo para eliminar.");
            return false;
        }

        try {
            articuloService.deleteById(sel.getIdarticulo());
            articulosMaster.remove(sel);
            limpiarFormulario();
            selectedArticulo.set(null);
            mensajeEstado.set("Artículo eliminado correctamente.");
            log.info("delete() exitoso para id={}", sel.getIdarticulo());
            return true;
        } catch (Exception e) {
            mensajeEstado.set("Error al eliminar: " + e.getMessage());
            log.error("Error en delete()", e);
            return false;
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Helpers privados
    // ─────────────────────────────────────────────────────────────────────────

    private void poblarFormulario(Articulo a) {
        idArticulo.set(a.getIdarticulo() != null ? a.getIdarticulo() : 0);
        codigo.set(nvl(a.getCodigo()));
        nombre.set(nvl(a.getNombre()));
        descripcion.set(nvl(a.getDescripcion()));
        precioVenta.set(a.getPrecioVenta() != null ? a.getPrecioVenta().toPlainString() : "0.00");
        stock.set(a.getStock() != null ? a.getStock() : 0);
        idcategoria.set(a.getIdcategoria() != null ? a.getIdcategoria() : 0);
        estado.set(Boolean.TRUE.equals(a.getEstado()));
    }

    private void limpiarFormulario() {
        idArticulo.set(0);
        codigo.set("");
        nombre.set("");
        descripcion.set("");
        precioVenta.set("0.00");
        stock.set(0);
        idcategoria.set(0);
        estado.set(true);
    }

    private boolean validar() {
        if (nombre.get() == null || nombre.get().isBlank()) {
            mensajeEstado.set("El campo 'Nombre' es obligatorio.");
            return false;
        }
        if (codigo.get() == null || codigo.get().isBlank()) {
            mensajeEstado.set("El campo 'Código' es obligatorio.");
            return false;
        }
        try {
            new BigDecimal(precioVenta.get());
        } catch (NumberFormatException e) {
            mensajeEstado.set("El precio de venta debe ser un número válido.");
            return false;
        }
        return true;
    }

    private Articulo construirArticuloDesdeFormulario() {
        Articulo a = new Articulo();
        int id = idArticulo.get();
        a.setIdarticulo(id == 0 ? null : id);
        a.setCodigo(codigo.get().trim());
        a.setNombre(nombre.get().trim());
        a.setDescripcion(descripcion.get().trim());
        a.setPrecioVenta(new BigDecimal(precioVenta.get()));
        a.setStock(stock.get());
        a.setIdcategoria(idcategoria.get() == 0 ? null : idcategoria.get());
        a.setEstado(estado.get());
        return a;
    }

    private static String nvl(String s) {
        return s != null ? s : "";
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Propiedades públicas (para enlace en el Controlador de Vista)
    // ─────────────────────────────────────────────────────────────────────────

    /** Lista observable ordenada y filtrada lista para enlazar al TableView. */
    public SortedList<Articulo> articulosProperty() {
        return articulosOrdenados;
    }

    public ObjectProperty<Articulo> selectedArticuloProperty() { return selectedArticulo; }
    public BooleanProperty modoNuevoProperty()                 { return modoNuevo; }
    public StringProperty  mensajeEstadoProperty()             { return mensajeEstado; }
    public BooleanProperty cargandoProperty()                  { return cargando; }

    // Campos del formulario
    public IntegerProperty idArticuloProperty()    { return idArticulo; }
    public StringProperty  codigoProperty()        { return codigo; }
    public StringProperty  nombreProperty()         { return nombre; }
    public StringProperty  descripcionProperty()    { return descripcion; }
    public StringProperty  precioVentaProperty()    { return precioVenta; }
    public IntegerProperty stockProperty()          { return stock; }
    public IntegerProperty idcategoriaProperty()    { return idcategoria; }
    public BooleanProperty estadoProperty()         { return estado; }
    public StringProperty  filtroBusquedaProperty() { return filtroBusqueda; }
}
