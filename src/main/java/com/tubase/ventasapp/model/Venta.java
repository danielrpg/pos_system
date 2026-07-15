package com.tubase.ventasapp.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>venta</b> (cabecera de venta).
 *
 * <pre>
 * venta (
 *   idventa           INT           PK AUTO_INCREMENT,
 *   idcliente         INT           FK → persona.idpersona,
 *   idusuario         INT           FK → usuario.idusuario,
 *   tipo_comprobante  VARCHAR(20),
 *   serie_comprobante VARCHAR(7),
 *   num_comprobante   VARCHAR(10),
 *   impuesto          DECIMAL(4,2)  NOT NULL,
 *   total             DECIMAL(11,2) NOT NULL,
 *   estado            VARCHAR(20)   DEFAULT 'Registrado',
 *   fecha             DATETIME      NOT NULL
 * )
 * </pre>
 */
public class Venta {

    private Integer       idventa;
    /** FK → {@link Persona} (tipo CLIENTE). */
    private Integer       idcliente;
    /** FK → {@link Usuario}. */
    private Integer       idusuario;
    private String        tipoComprobante;
    private String        serieComprobante;
    private String        numComprobante;
    private BigDecimal    impuesto;
    private BigDecimal    total;
    private String        estado;
    private LocalDateTime fecha;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Venta() {}

    public Venta(Integer idventa, Integer idcliente, Integer idusuario,
                 String tipoComprobante, String serieComprobante,
                 String numComprobante, BigDecimal impuesto,
                 BigDecimal total, String estado, LocalDateTime fecha) {
        this.idventa          = idventa;
        this.idcliente        = idcliente;
        this.idusuario        = idusuario;
        this.tipoComprobante  = tipoComprobante;
        this.serieComprobante = serieComprobante;
        this.numComprobante   = numComprobante;
        this.impuesto         = impuesto;
        this.total            = total;
        this.estado           = estado;
        this.fecha            = fecha;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer       getIdventa()                            { return idventa; }
    public void          setIdventa(Integer idventa)             { this.idventa = idventa; }

    public Integer       getIdcliente()                          { return idcliente; }
    public void          setIdcliente(Integer idcliente)         { this.idcliente = idcliente; }

    public Integer       getIdusuario()                          { return idusuario; }
    public void          setIdusuario(Integer idusuario)         { this.idusuario = idusuario; }

    public String        getTipoComprobante()                    { return tipoComprobante; }
    public void          setTipoComprobante(String tipo)         { this.tipoComprobante = tipo; }

    public String        getSerieComprobante()                   { return serieComprobante; }
    public void          setSerieComprobante(String serie)       { this.serieComprobante = serie; }

    public String        getNumComprobante()                     { return numComprobante; }
    public void          setNumComprobante(String num)           { this.numComprobante = num; }

    public BigDecimal    getImpuesto()                           { return impuesto; }
    public void          setImpuesto(BigDecimal impuesto)        { this.impuesto = impuesto; }

    public BigDecimal    getTotal()                              { return total; }
    public void          setTotal(BigDecimal total)              { this.total = total; }

    public String        getEstado()                             { return estado; }
    public void          setEstado(String estado)                { this.estado = estado; }

    public LocalDateTime getFecha()                              { return fecha; }
    public void          setFecha(LocalDateTime fecha)           { this.fecha = fecha; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Venta v)) return false;
        return Objects.equals(idventa, v.idventa);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idventa);
    }

    @Override
    public String toString() {
        return "Venta{idventa=" + idventa +
               ", total=" + total +
               ", estado='" + estado + '\'' +
               ", fecha=" + fecha + '}';
    }
}
