package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.DetalleCompra;

public class DetalleCompraService extends GenericService<DetalleCompra, Long>{

    protected DetalleCompraService(JpaRepository<DetalleCompra, Long> repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
