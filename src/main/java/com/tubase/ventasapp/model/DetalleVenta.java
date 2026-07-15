package com.tubase.ventasapp.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>detalle_venta</b>.
 *
 * <pre>
 * detalle_venta (
 *   iddetalle_venta  INT           PK AUTO_INCREMENT,
 *   idventa          INT           FK → venta.idventa,
 *   idarticulo       INT           FK → articulo.idarticulo,
 *   cantidad         INT           NOT NULL,
 *   precio           DECIMAL(11,2) NOT NULL,
 *   descuento        DECIMAL(11,2) DEFAULT 0.00
 * )
 * </pre>
 */
public class DetalleVenta {

    private Integer    iddetalleVenta;
    /** FK → {@link Venta}. */
    private Integer    idventa;
    /** FK → {@link Articulo}. */
    private Integer    idarticulo;
    private Integer    cantidad;
    private BigDecimal precio;
    private BigDecimal descuento;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public DetalleVenta() {}

    public DetalleVenta(Integer iddetalleVenta, Integer idventa, Integer idarticulo,
                        Integer cantidad, BigDecimal precio, BigDecimal descuento) {
        this.iddetalleVenta = iddetalleVenta;
        this.idventa        = idventa;
        this.idarticulo     = idarticulo;
        this.cantidad       = cantidad;
        this.precio         = precio;
        this.descuento      = descuento;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer    getIddetalleVenta()                            { return iddetalleVenta; }
    public void       setIddetalleVenta(Integer iddetalleVenta)      { this.iddetalleVenta = iddetalleVenta; }

    public Integer    getIdventa()                                   { return idventa; }
    public void       setIdventa(Integer idventa)                    { this.idventa = idventa; }

    public Integer    getIdarticulo()                                { return idarticulo; }
    public void       setIdarticulo(Integer idarticulo)              { this.idarticulo = idarticulo; }

    public Integer    getCantidad()                                  { return cantidad; }
    public void       setCantidad(Integer cantidad)                  { this.cantidad = cantidad; }

    public BigDecimal getPrecio()                                    { return precio; }
    public void       setPrecio(BigDecimal precio)                   { this.precio = precio; }

    public BigDecimal getDescuento()                                 { return descuento; }
    public void       setDescuento(BigDecimal descuento)             { this.descuento = descuento; }

    /**
     * Calcula el subtotal del ítem: (precio - descuento) * cantidad.
     *
     * @return subtotal calculado
     */
    public BigDecimal calcularSubtotal() {
        BigDecimal precioNeto = precio.subtract(
                descuento != null ? descuento : BigDecimal.ZERO);
        return precioNeto.multiply(BigDecimal.valueOf(cantidad));
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DetalleVenta d)) return false;
        return Objects.equals(iddetalleVenta, d.iddetalleVenta);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(iddetalleVenta);
    }

    @Override
    public String toString() {
        return "DetalleVenta{id=" + iddetalleVenta +
               ", idarticulo=" + idarticulo +
               ", cantidad=" + cantidad +
               ", precio=" + precio + '}';
    }
}
