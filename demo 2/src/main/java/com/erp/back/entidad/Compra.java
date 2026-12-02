package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name = "compras") @Getter @Setter
public class Compra {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_compra") private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "id_entidad", nullable = false)
    private Proveedor proveedor;

    private LocalDateTime fecha = LocalDateTime.now();
    private BigDecimal total;
    private String estado; // pendiente, pagada, cancelada


    @OneToMany(mappedBy = "compra", cascade = CascadeType.ALL, orphanRemoval = true)
private List<DetalleCompra> detalles = new ArrayList<>();


}