package com.erp.back.services;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Empresa;
import com.erp.back.repository.EmpresaRepository;

public class EmpresaService extends GenericService<Empresa, UUID>{

    protected EmpresaService(EmpresaRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
