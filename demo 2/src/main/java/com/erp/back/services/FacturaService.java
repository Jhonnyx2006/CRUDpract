package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Factura;
import com.erp.back.repository.FacturaRepository;

public class FacturaService extends GenericService<Factura, Long>{

    protected FacturaService(FacturaRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
