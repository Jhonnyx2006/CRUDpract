package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.DetalleVenta;
import com.erp.back.repository.DetalleVentaRepository;

public class DetalleVentaService extends GenericService<DetalleVenta, Long>{

    protected DetalleVentaService(DetalleVentaRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
