package com.tubase.ventasapp.service;

import com.tubase.ventasapp.model.Articulo;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz de servicio (DAO) para la entidad {@link Articulo}.
 *
 * <p>Define el contrato CRUD que deben implementar todas las fuentes de datos
 * (mock en memoria, SQLite, MySQL, etc.).</p>
 *
 * <p>Para conectar una implementación real, basta con crear una nueva clase que
 * implemente esta interfaz y re-enlazarla en {@link com.tubase.ventasapp.util.AppModule}.</p>
 */
public interface ArticuloService {

    /**
     * Retorna todos los artículos almacenados.
     *
     * @return lista (nunca {@code null})
     */
    List<Articulo> findAll();

    /**
     * Busca un artículo por su clave primaria.
     *
     * @param id identificador del artículo
     * @return {@link Optional} con el artículo si existe, vacío si no
     */
    Optional<Articulo> findById(int id);

    /**
     * Busca artículos cuyo nombre contenga la cadena especificada
     * (búsqueda parcial, sin distinción de mayúsculas).
     *
     * @param nombre fragmento de nombre
     * @return lista de coincidencias
     */
    List<Articulo> findByNombre(String nombre);

    /**
     * Guarda un artículo nuevo o actualiza uno existente.
     * <ul>
     *   <li>Si {@code articulo.getIdarticulo()} es {@code null} → INSERT.</li>
     *   <li>Si tiene ID → UPDATE.</li>
     * </ul>
     *
     * @param articulo entidad a persistir
     * @return el artículo guardado (con ID asignado en caso de INSERT)
     */
    Articulo save(Articulo articulo);

    /**
     * Elimina el artículo con el ID indicado.
     *
     * @param id identificador del artículo a eliminar
     */
    void deleteById(int id);

    /**
     * Retorna el total de artículos almacenados.
     *
     * @return cantidad de artículos
     */
    long count();
}
