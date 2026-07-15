package com.tubase.ventasapp.model;

import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>persona</b>.
 *
 * <pre>
 * persona (
 *   idpersona    INT          PK AUTO_INCREMENT,
 *   tipo_persona VARCHAR(20)  NOT NULL,   -- 'CLIENTE' | 'PROVEEDOR'
 *   nombre       VARCHAR(100) NOT NULL,
 *   tipo_doc     VARCHAR(20),             -- 'DNI' | 'RUC' | 'PASAPORTE'
 *   num_doc      VARCHAR(20)  UNIQUE,
 *   direccion    VARCHAR(200),
 *   telefono     VARCHAR(20),
 *   email        VARCHAR(100),
 *   estado       BIT          DEFAULT 1
 * )
 * </pre>
 */
public class Persona {

    private Integer idpersona;
    private String  tipoPersona;
    private String  nombre;
    private String  tipoDoc;
    private String  numDoc;
    private String  direccion;
    private String  telefono;
    private String  email;
    private Boolean estado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Persona() {}

    public Persona(Integer idpersona, String tipoPersona, String nombre,
                   String tipoDoc, String numDoc, String direccion,
                   String telefono, String email, Boolean estado) {
        this.idpersona  = idpersona;
        this.tipoPersona = tipoPersona;
        this.nombre     = nombre;
        this.tipoDoc    = tipoDoc;
        this.numDoc     = numDoc;
        this.direccion  = direccion;
        this.telefono   = telefono;
        this.email      = email;
        this.estado     = estado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer getIdpersona()                       { return idpersona; }
    public void    setIdpersona(Integer idpersona)      { this.idpersona = idpersona; }

    public String  getTipoPersona()                     { return tipoPersona; }
    public void    setTipoPersona(String tipoPersona)   { this.tipoPersona = tipoPersona; }

    public String  getNombre()                          { return nombre; }
    public void    setNombre(String nombre)             { this.nombre = nombre; }

    public String  getTipoDoc()                         { return tipoDoc; }
    public void    setTipoDoc(String tipoDoc)           { this.tipoDoc = tipoDoc; }

    public String  getNumDoc()                          { return numDoc; }
    public void    setNumDoc(String numDoc)             { this.numDoc = numDoc; }

    public String  getDireccion()                       { return direccion; }
    public void    setDireccion(String direccion)       { this.direccion = direccion; }

    public String  getTelefono()                        { return telefono; }
    public void    setTelefono(String telefono)         { this.telefono = telefono; }

    public String  getEmail()                           { return email; }
    public void    setEmail(String email)               { this.email = email; }

    public Boolean getEstado()                          { return estado; }
    public void    setEstado(Boolean estado)            { this.estado = estado; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Persona p)) return false;
        return Objects.equals(idpersona, p.idpersona);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idpersona);
    }

    @Override
    public String toString() {
        return "Persona{" +
               "idpersona="   + idpersona  +
               ", tipo='"     + tipoPersona + '\'' +
               ", nombre='"   + nombre     + '\'' +
               ", numDoc='"   + numDoc     + '\'' +
               '}';
    }
}
