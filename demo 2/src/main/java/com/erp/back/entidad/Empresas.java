package com.erp.back.entidad;


import jakarta.persistence.Column;

public class Empresas extends Entidad{
 

    // @Id 
    // @GeneratedValue (strategy = GenrationType.AUTO)
    // @Column(celumnDefinition = "UUID")
    // private UUID id_Entidad;
    
    @Column(name = "razon_social", length = 200)
    private String razonSocial;

    @Column(name = "nombre_comercial" , length = 150)
    private String nombreComercial;

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    

}
