package com.erp.back.entidad;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import com.erp.back.enums.Tipo;

@Entity
@Table(name = "empresas")
@DiscriminatorValue("moral")
@Getter @Setter
public class Empresa extends Entidad {

    @Column(name = "razon_social", nullable = false, length = 200)
    private String razonSocial;

    @Column(name = "nombre_comercial", length = 150)
    private String nombreComercial;

    @Override public Tipo getTipo() { return Tipo.MORAL; }
}