package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity @Table(name = "sucursales") @Getter @Setter
public class Sucursal {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_sucursal") private Long id;
    private String nombre;
    private String telefono;
}