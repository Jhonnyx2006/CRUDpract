package com.erp.back.entidad;

import jakarta.persistence.*;

@Entity
@Table(name = "Inventarios")
public class Inventarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_inventario")
    private Integer idInventario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_articulo", nullable = false)
    private Articulo articulo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_sucursal", nullable = false)
    private Sucursales sucursal;

    @Column(name = "stock")
    private Integer stock;

    @Column(name = "stock_minimo")
    private Integer stockMinimo;

    protected Inventarios() {
    }

    public Inventarios(Articulo articulo, Sucursales sucursal) {
        this.articulo = articulo;
        this.sucursal = sucursal;
    }

    public Integer getIdInventario() {
        return idInventario;
    }

    public void setIdInventario(Integer idInventario) {
        this.idInventario = idInventario;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(Integer stockMinimo) {
        this.stockMinimo = stockMinimo;
    }
}
