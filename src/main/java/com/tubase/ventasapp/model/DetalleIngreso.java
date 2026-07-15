package com.tubase.ventasapp.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>detalle_ingreso</b>.
 *
 * <pre>
 * detalle_ingreso (
 *   iddetalle_ingreso  INT           PK AUTO_INCREMENT,
 *   idingreso          INT           FK → ingreso.idingreso,
 *   idarticulo         INT           FK → articulo.idarticulo,
 *   cantidad           INT           NOT NULL,
 *   precio_compra      DECIMAL(11,2) NOT NULL,
 *   precio_venta       DECIMAL(11,2) NOT NULL
 * )
 * </pre>
 */
public class DetalleIngreso {

    private Integer    iddetalleIngreso;
    /** FK → {@link Ingreso}. */
    private Integer    idingreso;
    /** FK → {@link Articulo}. */
    private Integer    idarticulo;
    private Integer    cantidad;
    private BigDecimal precioCompra;
    private BigDecimal precioVenta;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public DetalleIngreso() {}

    public DetalleIngreso(Integer iddetalleIngreso, Integer idingreso, Integer idarticulo,
                          Integer cantidad, BigDecimal precioCompra, BigDecimal precioVenta) {
        this.iddetalleIngreso = iddetalleIngreso;
        this.idingreso        = idingreso;
        this.idarticulo       = idarticulo;
        this.cantidad         = cantidad;
        this.precioCompra     = precioCompra;
        this.precioVenta      = precioVenta;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer    getIddetalleIngreso()                              { return iddetalleIngreso; }
    public void       setIddetalleIngreso(Integer iddetalleIngreso)      { this.iddetalleIngreso = iddetalleIngreso; }

    public Integer    getIdingreso()                                     { return idingreso; }
    public void       setIdingreso(Integer idingreso)                    { this.idingreso = idingreso; }

    public Integer    getIdarticulo()                                    { return idarticulo; }
    public void       setIdarticulo(Integer idarticulo)                  { this.idarticulo = idarticulo; }

    public Integer    getCantidad()                                      { return cantidad; }
    public void       setCantidad(Integer cantidad)                      { this.cantidad = cantidad; }

    public BigDecimal getPrecioCompra()                                  { return precioCompra; }
    public void       setPrecioCompra(BigDecimal precioCompra)           { this.precioCompra = precioCompra; }

    public BigDecimal getPrecioVenta()                                   { return precioVenta; }
    public void       setPrecioVenta(BigDecimal precioVenta)             { this.precioVenta = precioVenta; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleIngreso d)) return false;
        return Objects.equals(iddetalleIngreso, d.iddetalleIngreso);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(iddetalleIngreso);
    }

    @Override
    public String toString() {
        return "DetalleIngreso{id=" + iddetalleIngreso +
               ", idarticulo=" + idarticulo +
               ", cantidad=" + cantidad +
               ", precioVenta=" + precioVenta + '}';
    }
}
