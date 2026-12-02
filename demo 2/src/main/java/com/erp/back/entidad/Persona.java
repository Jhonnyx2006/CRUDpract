package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.erp.back.enums.Tipo;

@Entity
@Table(name = "personas")
@DiscriminatorValue("fisica")
@Getter @Setter
public class Persona extends Entidad {

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(nullable = false, length = 150)
    private String apellido;

    @Override public Tipo getTipo() { return Tipo.FISICA; }
}