package com.tubase.ventasapp.model;

import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>usuario</b>.
 *
 * <pre>
 * usuario (
 *   idusuario    INT          PK AUTO_INCREMENT,
 *   idrol        INT          FK → rol.idrol,
 *   idpersona    INT          FK → persona.idpersona,
 *   username     VARCHAR(50)  NOT NULL UNIQUE,
 *   password     VARCHAR(200) NOT NULL,   -- hash bcrypt
 *   estado       BIT          DEFAULT 1
 * )
 * </pre>
 */
public class Usuario {

    private Integer idusuario;
    /** FK → {@link Rol}. */
    private Integer idrol;
    /** FK → {@link Persona}. */
    private Integer idpersona;
    private String  username;
    private String  password;
    private Boolean estado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Usuario() {}

    public Usuario(Integer idusuario, Integer idrol, Integer idpersona,
                   String username, String password, Boolean estado) {
        this.idusuario  = idusuario;
        this.idrol      = idrol;
        this.idpersona  = idpersona;
        this.username   = username;
        this.password   = password;
        this.estado     = estado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer getIdusuario()                       { return idusuario; }
    public void    setIdusuario(Integer idusuario)      { this.idusuario = idusuario; }

    public Integer getIdrol()                           { return idrol; }
    public void    setIdrol(Integer idrol)              { this.idrol = idrol; }

    public Integer getIdpersona()                       { return idpersona; }
    public void    setIdpersona(Integer idpersona)      { this.idpersona = idpersona; }

    public String  getUsername()                        { return username; }
    public void    setUsername(String username)         { this.username = username; }

    public String  getPassword()                        { return password; }
    public void    setPassword(String password)         { this.password = password; }

    public Boolean getEstado()                          { return estado; }
    public void    setEstado(Boolean estado)            { this.estado = estado; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario u)) return false;
        return Objects.equals(idusuario, u.idusuario);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idusuario);
    }

    @Override
    public String toString() {
        return "Usuario{idusuario=" + idusuario + ", username='" + username + "'}";
    }
}
