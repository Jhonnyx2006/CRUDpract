package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity @Table(name = "usuarios") @Getter @Setter
public class Usuario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario") private Long id;

    private String nombre;
    private String apellido;

    @Column(unique = true, length = 150) private String email;
    private String password;
    private String rol;
}