package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.UUID;

@Entity
@Table(name = "proveedores")
@Getter @Setter
public class Proveedor {

    @Id
    @Column(name = "id_entidad", columnDefinition = "UUID")
    private UUID idEntidad;

    @OneToOne(fetch = FetchType.LAZY)
    @MapsId
    @JoinColumn(name = "id_entidad")
    private Entidad entidad;

    @Column(length = 100)
    private String contacto;

    @Column(name = "condiciones_pago", length = 50)
    private String condicionesPago;
}