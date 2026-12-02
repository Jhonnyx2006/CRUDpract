package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "clientes")
@Getter @Setter
public class Cliente {

    @Id
    @Column(name = "id_entidad", columnDefinition = "UUID")
    private UUID idEntidad;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id_entidad")
    private Entidad entidad;

    @Column(name = "es_mostrador", nullable = false)
    private boolean esMostrador = false;

    @Column(name = "credito_maximo", precision = 12, scale = 2)
    private BigDecimal creditoMaximo = BigDecimal.ZERO;

    @Column(name = "condiciones_pago", length = 50)
    private String condicionesPago;
}