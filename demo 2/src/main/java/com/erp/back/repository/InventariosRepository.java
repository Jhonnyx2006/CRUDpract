package com.erp.back.repository;

import com.erp.back.entidad.Inventarios;

public interface InventariosRepository extends Repository<Inventarios, Integer> {

    @NativeQuery("SELECT * FROM Inventarios")
    Collection<Inventarios> getAllInventarios();

    @NativeQuery("SELECT * FROM Inventarios WHERE id_inventarios = ?1")
    Optional<Inventarios> buscarPorId(Integer idInventario);

    @NativeQuery("SELECT * FROM Inventarios WHERE id_articulo = ?1")
    Collection<Inventarios> buscarPorArticulo(Integer idArticulo);

    @NativeQuery("SELECT * FROM Inventarios WHERE id_sucursal = ?1")
    Collection<Inventarios> buscarPorSucursal(Integer idSucursal);

    @NativeQuery("SELECT * FROM Inventarios WHERE stock <= stock_minimo")
    Collection<Inventarios> buscarConStockBajo();
}
