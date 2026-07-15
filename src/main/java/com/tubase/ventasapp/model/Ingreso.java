package com.tubase.ventasapp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>ingreso</b> (cabecera de compra/ingreso).
 *
 * <pre>
 * ingreso (
 *   idingreso        INT           PK AUTO_INCREMENT,
 *   idproveedor      INT           FK → persona.idpersona,
 *   idusuario        INT           FK → usuario.idusuario,
 *   tipo_comprobante VARCHAR(20),
 *   serie_comprobante VARCHAR(7),
 *   num_comprobante  VARCHAR(10),
 *   fecha            DATETIME      NOT NULL,
 *   impuesto         DECIMAL(4,2)  NOT NULL,
 *   total            DECIMAL(11,2) NOT NULL,
 *   estado           VARCHAR(20)   DEFAULT 'Registrado'
 * )
 * </pre>
 */
public class Ingreso {

    private Integer        idingreso;
    /** FK → {@link Persona} (tipo PROVEEDOR). */
    private Integer        idproveedor;
    /** FK → {@link Usuario}. */
    private Integer        idusuario;
    private String         tipoComprobante;
    private String         serieComprobante;
    private String         numComprobante;
    private LocalDateTime  fecha;
    private BigDecimal     impuesto;
    private BigDecimal     total;
    private String         estado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Ingreso() {}

    public Ingreso(Integer idingreso, Integer idproveedor, Integer idusuario,
                   String tipoComprobante, String serieComprobante,
                   String numComprobante, LocalDateTime fecha,
                   BigDecimal impuesto, BigDecimal total, String estado) {
        this.idingreso        = idingreso;
        this.idproveedor      = idproveedor;
        this.idusuario        = idusuario;
        this.tipoComprobante  = tipoComprobante;
        this.serieComprobante = serieComprobante;
        this.numComprobante   = numComprobante;
        this.fecha            = fecha;
        this.impuesto         = impuesto;
        this.total            = total;
        this.estado           = estado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer       getIdingreso()                            { return idingreso; }
    public void          setIdingreso(Integer idingreso)           { this.idingreso = idingreso; }

    public Integer       getIdproveedor()                          { return idproveedor; }
    public void          setIdproveedor(Integer idproveedor)       { this.idproveedor = idproveedor; }

    public Integer       getIdusuario()                            { return idusuario; }
    public void          setIdusuario(Integer idusuario)           { this.idusuario = idusuario; }

    public String        getTipoComprobante()                      { return tipoComprobante; }
    public void          setTipoComprobante(String tipo)           { this.tipoComprobante = tipo; }

    public String        getSerieComprobante()                     { return serieComprobante; }
    public void          setSerieComprobante(String serie)         { this.serieComprobante = serie; }

    public String        getNumComprobante()                       { return numComprobante; }
    public void          setNumComprobante(String num)             { this.numComprobante = num; }

    public LocalDateTime getFecha()                                { return fecha; }
    public void          setFecha(LocalDateTime fecha)             { this.fecha = fecha; }

    public BigDecimal    getImpuesto()                             { return impuesto; }
    public void          setImpuesto(BigDecimal impuesto)          { this.impuesto = impuesto; }

    public BigDecimal    getTotal()                                { return total; }
    public void          setTotal(BigDecimal total)                { this.total = total; }

    public String        getEstado()                               { return estado; }
    public void          setEstado(String estado)                  { this.estado = estado; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Ingreso i)) return false;
        return Objects.equals(idingreso, i.idingreso);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idingreso);
    }

    @Override
    public String toString() {
        return "Ingreso{idingreso=" + idingreso + ", total=" + total + ", estado='" + estado + "'}";
    }
}
