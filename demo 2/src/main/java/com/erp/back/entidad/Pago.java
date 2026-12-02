package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "pagos")
@Getter
@Setter
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_venta", nullable = false)
    private Venta venta;

    private String metodo;      // tarjeta, transferencia, efectivo

    private String referencia;  // folio bancario, ticket, etc.

    private BigDecimal monto;

    private LocalDateTime fecha = LocalDateTime.now();

    private String estado;      // pendiente, confirmado, rechazado

 
}
