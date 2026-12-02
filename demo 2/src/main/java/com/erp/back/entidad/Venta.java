package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name = "ventas") @Getter @Setter
public class Venta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_venta") private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_entidad", nullable = false)
    private Cliente cliente;

    private LocalDateTime fecha = LocalDateTime.now();
    private BigDecimal total;
    private String metodoPago;   // tarjeta, efectivo, transferencia
    private String estado;       // pendiente, pagada, cancelada


@OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
private List<DetalleVenta> detalles = new ArrayList<>();    private String tipoVenta;    // fisica u online





}