package com.tubase.ventasapp.model;

import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>categoria</b>.
 *
 * <pre>
 * categoria (
 *   idcategoria  INT         PK AUTO_INCREMENT,
 *   nombre       VARCHAR(50) NOT NULL,
 *   descripcion  VARCHAR(200),
 *   estado       BIT         DEFAULT 1
 * )
 * </pre>
 */
public class Categoria {

    private Integer idcategoria;
    private String  nombre;
    private String  descripcion;
    private Boolean estado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Categoria() {}

    public Categoria(Integer idcategoria, String nombre, String descripcion, Boolean estado) {
        this.idcategoria = idcategoria;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.estado      = estado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer getIdcategoria()                      { return idcategoria; }
    public void    setIdcategoria(Integer idcategoria)   { this.idcategoria = idcategoria; }

    public String  getNombre()                           { return nombre; }
    public void    setNombre(String nombre)              { this.nombre = nombre; }

    public String  getDescripcion()                      { return descripcion; }
    public void    setDescripcion(String descripcion)    { this.descripcion = descripcion; }

    public Boolean getEstado()                           { return estado; }
    public void    setEstado(Boolean estado)             { this.estado = estado; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Categoria c)) return false;
        return Objects.equals(idcategoria, c.idcategoria);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idcategoria);
    }

    @Override
    public String toString() {
        return "Categoria{" +
               "idcategoria=" + idcategoria +
               ", nombre='"   + nombre      + '\'' +
               ", estado="    + estado      +
               '}';
    }
}
