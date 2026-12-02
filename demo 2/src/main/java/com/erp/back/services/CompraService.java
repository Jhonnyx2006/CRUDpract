package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Compra;
import com.erp.back.repository.CompraRepository;

public class CompraService extends GenericService<Compra, Long>{

    protected CompraService(CompraRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
