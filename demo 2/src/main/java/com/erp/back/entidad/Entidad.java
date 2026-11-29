package com.erp.back.entidad;

import jakarta.persistence.*; //para que carajo era estro. ?  creoq eu viene con JPA
 

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import java.time.LocalDate;

import com.erp.back.enums.Tipo;



@Entity //no nombrar entity a una clase, haha 
@Table(name = "Entity")
public  class Entidad { //abstracta, posiblemente me arrepienta de esto


@Id
@GeneratedValue(strategy = GenerationType.AUTO)
@Column(columnDefinition = "UUID")
private UUID id_Entidad;


public UUID getId_Entidad() {
    return id_Entidad;
}

public void setId_Entidad(UUID id_Entidad) {
    this.id_Entidad = id_Entidad;
}

@Enumerated(EnumType.STRING) 
@Column(name = "tipo", nullable = false, length = 20)
private Tipo tipo;


public Tipo getTipo() {
    return tipo;
}

public void setTipo(Tipo tipo) {
    this.tipo = tipo;
}

@Column(name = "RFC", length = 20)
private String rfc;

public String getRfc() {
    return rfc;
}
public void setRfc(String rfc) {
    this.rfc = rfc;

}

@Column(name = "email", length = 150)
private String email;

 

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

@Column(name = "telefono", length = 20)
private Integer telefono;

public Integer getTelefono() {
    return telefono;
}
public void setTelefono(Integer telefono) {
    this.telefono = telefono;
}


@Column(name = "activo")
private boolean activo = true;

public boolean getActivo(boolean activo) {
    return  activo; 
}

public void setActivo(boolean activo) {
    this.activo = activo;
}

@Column(name = "fechaCreacion")
private  LocalDate fechaCreacion = LocalDate.now();


public LocalDate getFechaCreacion() {
    return fechaCreacion;
}
public void setFechaCreacion(LocalDate fechaCreacion) {
    this.fechaCreacion = fechaCreacion;
}


 

} 
