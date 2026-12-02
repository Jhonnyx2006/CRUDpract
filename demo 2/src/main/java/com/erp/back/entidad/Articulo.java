package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Entity @Table(name = "articulos") @Getter @Setter
public class Articulo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_articulo") private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_seccion", nullable = false)
    private Seccion seccion;

    private String nombre;
    private String descripcion;
    private BigDecimal precio;

    @Column(unique = true, length = 50)
    private String sku;

    private String marca;
    private String modelo;
    private boolean activo = true;
}