// ArticuloService.java
package com.erp.back.services;

import java.util.Collection;

import org.springframework.stereotype.Service;

import com.erp.back.entidad.Articulos;
import com.erp.back.repository.ArticulosRepository;

@Service("articuloService")
public class ArticuloService {

    private final ArticulosRepository articulosRepository;

    ArticuloService(ArticulosRepository articulosRepository) {
        this.articulosRepository = articulosRepository;
    }

    public Collection<Articulos> getAllArticulos() {
        return articulosRepository.getAllArticulos();
    }

    public Articulos searchById(Integer idArticulo) {
        return articulosRepository.buscarPorId(idArticulo);
    }

    public Articulos searchBySku(String sku) {
        return articulosRepository.buscarPorSku(sku);
    }

    public Collection<Articulos> searchBySeccion(Integer idSeccion) {
        return articulosRepository.buscarPorSeccion(idSeccion);
    }

    public Collection<Articulos> searchByNombre(String nombre) {
        return articulosRepository.buscarPorNombre(nombre);
    }

    public Collection<Articulos> searchByMarca(String marca) {
        return articulosRepository.buscarPorMarca(marca);
    }

    public Collection<Articulos> searchByModelo(String modelo) {
        return articulosRepository.buscarPorModelo(modelo);
    }

    public Collection<Articulos> searchActivos() {
        return articulosRepository.buscarActivos();
    }
}
