package com.tubase.ventasapp.model;

import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>rol</b>.
 *
 * <pre>
 * rol (
 *   idrol        INT         PK AUTO_INCREMENT,
 *   nombre       VARCHAR(50) NOT NULL UNIQUE,
 *   descripcion  VARCHAR(200),
 *   estado       BIT         DEFAULT 1
 * )
 * </pre>
 */
public class Rol {

    private Integer idrol;
    private String  nombre;
    private String  descripcion;
    private Boolean estado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Rol() {}

    public Rol(Integer idrol, String nombre, String descripcion, Boolean estado) {
        this.idrol       = idrol;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.estado      = estado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer getIdrol()                       { return idrol; }
    public void    setIdrol(Integer idrol)          { this.idrol = idrol; }

    public String  getNombre()                      { return nombre; }
    public void    setNombre(String nombre)         { this.nombre = nombre; }

    public String  getDescripcion()                 { return descripcion; }
    public void    setDescripcion(String desc)      { this.descripcion = desc; }

    public Boolean getEstado()                      { return estado; }
    public void    setEstado(Boolean estado)        { this.estado = estado; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Rol r)) return false;
        return Objects.equals(idrol, r.idrol);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idrol);
    }

    @Override
    public String toString() {
        return "Rol{idrol=" + idrol + ", nombre='" + nombre + "'}";
    }
}
