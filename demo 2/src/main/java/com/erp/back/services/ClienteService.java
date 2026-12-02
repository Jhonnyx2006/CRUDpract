package com.erp.back.services;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Cliente;
import com.erp.back.repository.ClienteRepository;

public class ClienteService extends GenericService<Cliente, UUID>{

    protected ClienteService(ClienteRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
