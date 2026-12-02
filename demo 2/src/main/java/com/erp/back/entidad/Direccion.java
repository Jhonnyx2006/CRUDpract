package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity @Table(name = "direcciones") @Getter @Setter
public class Direccion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_direccion") private Long id;
    private String calle;
    private String numeroExterior;
    private String numeroInterior;
    private String colonia;
    private String ciudad;
    private String estado;
    private String pais;
    private String codigoPostal;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private boolean activo = true;
}