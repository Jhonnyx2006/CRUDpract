package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.erp.back.entidad.Articulo;
import com.erp.back.entidad.Seccion;
import com.erp.back.repository.SeccionRepository;

@Service 
public class SeccionService extends GenericService<Seccion, Long> {

    protected SeccionService(SeccionRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
