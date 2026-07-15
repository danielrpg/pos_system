package com.tubase.ventasapp.model;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Modelo de datos para la tabla <b>articulo</b>.
 *
 * <pre>
 * articulo (
 *   idarticulo      INT             PK AUTO_INCREMENT,
 *   idcategoria     INT             FK → categoria.idcategoria,
 *   codigo          VARCHAR(50)     UNIQUE NOT NULL,
 *   nombre          VARCHAR(100)    NOT NULL,
 *   descripcion     VARCHAR(250),
 *   precio_venta    DECIMAL(10,2)   NOT NULL DEFAULT 0.00,
 *   stock           INT             NOT NULL DEFAULT 0,
 *   imagen          VARCHAR(250),
 *   estado          BIT             DEFAULT 1
 * )
 * </pre>
 */
public class Articulo {

    private Integer    idarticulo;
    /** Clave foránea a {@link Categoria}. */
    private Integer    idcategoria;
    private String     codigo;
    private String     nombre;
    private String     descripcion;
    private BigDecimal precioVenta;
    private Integer    stock;
    private String     imagen;
    private Boolean    estado;

    // ─────────────────────────────────────────────────────────────────────────
    //  Constructores
    // ─────────────────────────────────────────────────────────────────────────

    public Articulo() {}

    public Articulo(Integer idarticulo, Integer idcategoria, String codigo,
                    String nombre, String descripcion, BigDecimal precioVenta,
                    Integer stock, String imagen, Boolean estado) {
        this.idarticulo  = idarticulo;
        this.idcategoria = idcategoria;
        this.codigo      = codigo;
        this.nombre      = nombre;
        this.descripcion = descripcion;
        this.precioVenta = precioVenta;
        this.stock       = stock;
        this.imagen      = imagen;
        this.estado      = estado;
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Getters y Setters
    // ─────────────────────────────────────────────────────────────────────────

    public Integer    getIdarticulo()                        { return idarticulo; }
    public void       setIdarticulo(Integer idarticulo)      { this.idarticulo = idarticulo; }

    public Integer    getIdcategoria()                       { return idcategoria; }
    public void       setIdcategoria(Integer idcategoria)    { this.idcategoria = idcategoria; }

    public String     getCodigo()                            { return codigo; }
    public void       setCodigo(String codigo)               { this.codigo = codigo; }

    public String     getNombre()                            { return nombre; }
    public void       setNombre(String nombre)               { this.nombre = nombre; }

    public String     getDescripcion()                       { return descripcion; }
    public void       setDescripcion(String descripcion)     { this.descripcion = descripcion; }

    public BigDecimal getPrecioVenta()                       { return precioVenta; }
    public void       setPrecioVenta(BigDecimal precioVenta) { this.precioVenta = precioVenta; }

    public Integer    getStock()                             { return stock; }
    public void       setStock(Integer stock)                { this.stock = stock; }

    public String     getImagen()                            { return imagen; }
    public void       setImagen(String imagen)               { this.imagen = imagen; }

    public Boolean    getEstado()                            { return estado; }
    public void       setEstado(Boolean estado)              { this.estado = estado; }

    // ─────────────────────────────────────────────────────────────────────────
    //  equals, hashCode, toString
    // ─────────────────────────────────────────────────────────────────────────

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Articulo a)) return false;
        return Objects.equals(idarticulo, a.idarticulo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idarticulo);
    }

    @Override
    public String toString() {
        return "Articulo{" +
               "idarticulo="  + idarticulo  +
               ", codigo='"   + codigo      + '\'' +
               ", nombre='"   + nombre      + '\'' +
               ", precio="    + precioVenta +
               ", stock="     + stock       +
               ", estado="    + estado      +
               '}';
    }
}
