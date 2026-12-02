package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Pago;
import com.erp.back.repository.PagoRepository;

public class PagoService extends GenericService<Pago, Long>{

    protected PagoService(PagoRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
