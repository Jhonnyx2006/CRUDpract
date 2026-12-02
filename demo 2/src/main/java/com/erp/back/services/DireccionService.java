package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Direccion;
import com.erp.back.repository.SucursalRepository;

public class DireccionService extends GenericService<Direccion, Long> {

    protected DireccionService(JpaRepository<Direccion, Long> repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
