package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.EntidadDireccionHistorial;
import com.erp.back.repository.EntidadDireccionHistorialRepository;

public class EntidadDireccionHistorialService extends GenericService<EntidadDireccionHistorial, Long>{

    protected EntidadDireccionHistorialService(EntidadDireccionHistorialRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
