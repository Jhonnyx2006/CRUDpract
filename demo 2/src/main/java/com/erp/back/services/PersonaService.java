package com.erp.back.services;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Persona;
import com.erp.back.repository.PersonaRepository;

public class PersonaService extends GenericService<Persona, UUID>{

    protected PersonaService(JpaRepository<Persona, UUID> repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
