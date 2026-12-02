package com.erp.back.services;

import com.erp.back.entidad.Articulo;
import com.erp.back.repository.ArticuloRepository;
import org.springframework.stereotype.Service;

@Service
public class ArticuloService extends GenericService<Articulo, Long> {
    public ArticuloService(ArticuloRepository repo) { super(repo); }
}