package com.erp.back.repository;

import java.math.BigDecimal;
import java.util.Collection;

import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.Repository;

import com.erp.back.entidad.DetalleCompras;

public interface DetalleComprasRepository extends Repository<DetalleCompras, Integer> {

    @NativeQuery("Select * FROM DetalleCompras")
    Collection<DetalleCompras> getAllDetalleCompras();

    @NativeQuery("Select * FROM DetalleCompras WHERE id_compra =?1")
    Collection<DetalleCompras> buscarPorCompra(Integer idCompra);

    @NativeQuery("Select * FROM DetalleCompras WHERE id_articulo=?1")
    Collection<DetalleCompras> buscarPorArticulo(Integer idArticulo);

    @NativeQuery("SELECT * FROM DetalleCompras WHERE cantidad = ?1")
    Collection<DetalleCompras> buscarPorCantidad(Integer cantidad);

    @NativeQuery("SELECT * FROM DetalleCompras WHERE precio_unitario = ?1")
    Collection<DetalleCompras> buscarPorPrecio(BigDecimal precioUnitario);

}
