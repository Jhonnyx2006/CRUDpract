package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Venta;
import com.erp.back.repository.VentaRepository;

public class VentaService extends GenericService<Venta, Long> {

    protected VentaService(VentaRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
