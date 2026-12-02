package com.erp.back.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Usuario;
import com.erp.back.repository.UsuarioRepository;

public class UsuarioService extends GenericService<Usuario, Long>{

    protected UsuarioService(UsuarioRepository repo) {
        super(repo);
        //TODO Auto-generated constructor stub
    }
    
}
