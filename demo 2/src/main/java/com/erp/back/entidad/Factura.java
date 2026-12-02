package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity @Table(name = "facturas") @Getter @Setter
public class Factura {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_factura") private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_venta", nullable = false) private Venta venta;

    @Column(unique = true, length = 50) private String folio;
    private LocalDateTime fecha = LocalDateTime.now();
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
}