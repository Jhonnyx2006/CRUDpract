//DetalleCompras.java
package com.erp.back.entidad;

import jakarta.persistence.*;

import com.erp.back.entidad.Compra;
import com.erp.back.entidad.Articulo;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import java.math.BigDecimal;

@Entity
@Table(name = "DetalleCompras")
public class DetalleCompras {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_compra")
    private Integer idDetalleCompras;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_compra", nullable = false)
    private Compra compra;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_articulo", nullable = false)
    private Articulo articulo;

    @Column(name = "cantidad")
    private Integer cantidad;

    @Digits(integer = 8, fraction = 2)
    @DecimalMin("0.00")
    @Column(name = "precio_unitario", precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    protected DetalleCompras() {
    }

    public DetalleCompras(Compras compra, Articulo articulo) {
        this.compra = compra;
        this.articulo = articulo;
    }

	public Integer getIdDetalleCompras() {
		return idDetalleCompras;
	}

	public void setIdDetalleCompras(Integer idDetalleCompras) {
		this.idDetalleCompras = idDetalleCompras;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public BigDecimal getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(BigDecimal precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

}
