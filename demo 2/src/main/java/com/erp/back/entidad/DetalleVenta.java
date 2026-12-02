package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity @Table(name = "detalle_ventas") @Getter @Setter
public class DetalleVenta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_detalle_venta") private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JsonIgnore 
    @JoinColumn(name = "id_venta", nullable = false) private Venta venta;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_articulo", nullable = false) private Articulo articulo;

    private int cantidad;
    private BigDecimal precioUnitario;
}