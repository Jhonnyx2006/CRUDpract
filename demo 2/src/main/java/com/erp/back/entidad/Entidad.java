package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.util.UUID;
import com.erp.back.enums.Tipo;

@Entity
@Table(name = "entidades")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING, length = 20)
@Getter @Setter
public abstract class Entidad {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id_entidad", columnDefinition = "UUID")
    private UUID idEntidad;

    @Column(name = "rfc", length = 20, unique = true)
    private String rfc;

    @Column(name = "email", length = 150)
    private String email;

    @Column(name = "telefono", length = 20)
    private String telefono;

    @Column(name = "activo")
    private boolean activo = true;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion = LocalDate.now();

    /** Se resuelve en las subclases (FISICA / MORAL). */
    public abstract Tipo getTipo();
}