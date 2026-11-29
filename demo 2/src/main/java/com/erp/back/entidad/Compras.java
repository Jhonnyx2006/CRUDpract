package com.erp.back.entidad;

import jakarta.persistence.*;
import java.time.LocalDate;


@Entity
@Table (name = "Compras")
public class Compras {


    @Column(name = "fecha")
    private LocalDate fecha = LocalDate.now;

    @Column (name = "total")
    public

}
