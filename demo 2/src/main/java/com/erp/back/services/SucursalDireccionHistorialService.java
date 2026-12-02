package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.SucursalDireccionHistorial;
import com.erp.back.repository.SucursalDireccionHistorialRepository;
import com.erp.back.repository.SucursalRepository;

public class SucursalDireccionHistorialService extends GenericService<SucursalDireccionHistorial, Long>{

    protected SucursalDireccionHistorialService(SucursalDireccionHistorialRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
