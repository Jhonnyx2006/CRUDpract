package com.erp.back.services;

import com.erp.back.dto.*;
import com.erp.back.entidad.*;
import com.erp.back.mapper.Mappers;
import com.erp.back.repository.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.NoSuchElementException;

@Service
@Transactional(readOnly = true)
public class ArticuloCrudService {

    private final ArticuloRepository articuloRepo;
    private final SeccionRepository seccionRepo;

    public ArticuloCrudService(ArticuloRepository articuloRepo, SeccionRepository seccionRepo) {
        this.articuloRepo = articuloRepo;
        this.seccionRepo = seccionRepo;
    }

    public Page<ArticuloResponse> findAll(Pageable p) {
        return articuloRepo.findAll(p).map(Mappers::toResponse);
    }

    public ArticuloResponse findById(Long id) {
        return Mappers.toResponse(articuloRepo.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Artículo " + id)));
    }

    @Transactional
    public ArticuloResponse create(ArticuloRequest req) {
        Seccion seccion = seccionRepo.findById(req.seccionId())
            .orElseThrow(() -> new NoSuchElementException("Sección " + req.seccionId()));
        Articulo a = new Articulo();
        apply(a, req, seccion);
        return Mappers.toResponse(articuloRepo.save(a));
    }

    @Transactional
    public ArticuloResponse update(Long id, ArticuloRequest req) {
        Articulo a = articuloRepo.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Artículo " + id));
        Seccion seccion = seccionRepo.findById(req.seccionId())
            .orElseThrow(() -> new NoSuchElementException("Sección " + req.seccionId()));
        apply(a, req, seccion);
        return Mappers.toResponse(articuloRepo.save(a));
    }

    @Transactional
    public void delete(Long id) {
        if (!articuloRepo.existsById(id))
            throw new NoSuchElementException("Artículo " + id);
        articuloRepo.deleteById(id);
    }

    private void apply(Articulo a, ArticuloRequest r, Seccion s) {
        a.setSeccion(s);
        a.setNombre(r.nombre());
        a.setDescripcion(r.descripcion());
        a.setPrecio(r.precio());
        a.setSku(r.sku());
        a.setMarca(r.marca());
        a.setModelo(r.modelo());
        a.setActivo(r.activo());
    }
}