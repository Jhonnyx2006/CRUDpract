package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Inventario;
import com.erp.back.repository.InventarioRepository;

public class InventarioService extends  GenericService<Inventario, Long>{

    protected InventarioService(InventarioRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
