package com.erp.back.services;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Proveedor;
import com.erp.back.repository.ProveedorRepository;

public class ProveedorService extends GenericService<Proveedor, UUID>{

    protected ProveedorService(ProveedorRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
