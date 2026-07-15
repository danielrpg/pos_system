package com.tubase.ventasapp.service.impl;

import com.tubase.ventasapp.model.Articulo;
import com.tubase.ventasapp.service.ArticuloService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests unitarios para {@link ArticuloServiceImpl}.
 *
 * <p>Se ejecutan sin base de datos ni JavaFX, usando únicamente la
 * implementación en memoria.</p>
 *
 * <p><b>Ejecutar:</b> {@code mvn test}</p>
 */
@DisplayName("ArticuloServiceImpl – Tests CRUD")
class ArticuloServiceImplTest {

    private ArticuloService service;

    @BeforeEach
    void setUp() {
        // Cada test comienza con una instancia fresca con datos de seed
        service = new ArticuloServiceImpl();
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  findAll
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("findAll() debe retornar todos los artículos del seed")
    void findAll_shouldReturnSeededItems() {
        List<Articulo> lista = service.findAll();
        assertFalse(lista.isEmpty(), "La lista no debe estar vacía");
        assertTrue(lista.size() >= 7, "Debe haber al menos los 7 artículos del seed");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  findById
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("findById() debe retornar artículo existente")
    void findById_existingId_shouldReturnArticulo() {
        Optional<Articulo> result = service.findById(1);
        assertTrue(result.isPresent(), "Debe encontrar el artículo con id=1");
        assertEquals("ART-001", result.get().getCodigo());
    }

    @Test
    @DisplayName("findById() debe retornar Optional vacío para ID inexistente")
    void findById_nonExistingId_shouldReturnEmpty() {
        Optional<Articulo> result = service.findById(999);
        assertTrue(result.isEmpty(), "No debe encontrar artículo con id=999");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  findByNombre
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("findByNombre() debe filtrar artículos por nombre parcial")
    void findByNombre_partialMatch_shouldReturnMatches() {
        List<Articulo> result = service.findByNombre("Laptop");
        assertFalse(result.isEmpty());
        assertTrue(result.stream().allMatch(a ->
                a.getNombre().toLowerCase().contains("laptop")));
    }

    @Test
    @DisplayName("findByNombre(null) debe retornar todos los artículos")
    void findByNombre_null_shouldReturnAll() {
        List<Articulo> all    = service.findAll();
        List<Articulo> result = service.findByNombre(null);
        assertEquals(all.size(), result.size());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  save (INSERT)
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("save() debe asignar ID y persistir un artículo nuevo")
    void save_newArticulo_shouldAssignIdAndPersist() {
        long countBefore = service.count();

        Articulo nuevo = new Articulo(null, 1, "ART-NEW", "Artículo Nuevo",
                "Descripción", new BigDecimal("99.99"), 10, null, true);
        Articulo saved = service.save(nuevo);

        assertNotNull(saved.getIdarticulo(), "El ID debe ser asignado");
        assertEquals(countBefore + 1, service.count(), "El conteo debe incrementar en 1");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  save (UPDATE)
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("save() debe actualizar un artículo existente sin cambiar el conteo")
    void save_existingArticulo_shouldUpdateWithoutChangingCount() {
        Articulo articulo = service.findById(1).orElseThrow();
        long countBefore  = service.count();

        articulo.setNombre("Nombre Modificado");
        service.save(articulo);

        assertEquals(countBefore, service.count(), "El conteo no debe cambiar en un UPDATE");
        assertEquals("Nombre Modificado",
                service.findById(1).orElseThrow().getNombre());
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  deleteById
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("deleteById() debe reducir el conteo en 1")
    void deleteById_existingId_shouldReduceCount() {
        long countBefore = service.count();
        service.deleteById(1);
        assertEquals(countBefore - 1, service.count());
        assertTrue(service.findById(1).isEmpty(), "El artículo eliminado no debe encontrarse");
    }

    @Test
    @DisplayName("deleteById() para ID inexistente no debe lanzar excepción")
    void deleteById_nonExistingId_shouldNotThrow() {
        assertDoesNotThrow(() -> service.deleteById(9999));
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Validación de entradas
    // ─────────────────────────────────────────────────────────────────────────

    @Test
    @DisplayName("save(null) debe lanzar NullPointerException")
    void save_null_shouldThrowNPE() {
        assertThrows(NullPointerException.class, () -> service.save(null));
    }
}
