package com.erp.back.repository;

import java.util.Collection;

import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.Repository;

import com.erp.back.entidad.Articulos;

public interface ArticulosRepository extends Repository<Articulos, Integer> {

    @NativeQuery("SELECT * FROM Articulos")
    Collection<Articulos> getAllArticulos();

    @NativeQuery("SELECT * FROM Articulos WHERE id_articulo = ?1")
    Articulos buscarPorId(Integer idArticulo);

    @NativeQuery("SELECT * FROM Articulos WHERE sku = ?1")
    Articulos buscarPorSku(String sku);

    @NativeQuery("SELECT * FROM Articulos WHERE id_seccion = ?1")
    Collection<Articulos> buscarPorSeccion(Integer idSeccion);

    @NativeQuery("SELECT * FROM Articulos WHERE nombre = ?1")
    Collection<Articulos> buscarPorNombre(String nombre);

    @NativeQuery("SELECT * FROM Articulos WHERE marca = ?1")
    Collection<Articulos> buscarPorMarca(String marca);

    @NativeQuery("SELECT * FROM Articulos WHERE modelo = ?1")
    Collection<Articulos> buscarPorModelo(String modelo);

    @NativeQuery("SELECT * FROM Articulos WHERE activo = 1")
    Collection<Articulos> buscarActivos();
}
