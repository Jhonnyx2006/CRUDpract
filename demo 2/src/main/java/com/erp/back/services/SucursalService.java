package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Sucursal;
import com.erp.back.repository.SucursalRepository;

public class SucursalService extends GenericService<Sucursal, Long>{

    protected SucursalService(SucursalRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
