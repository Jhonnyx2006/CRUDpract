package com.erp.back.mapper;

import com.erp.back.dto.*;
import com.erp.back.entidad.*;
import java.util.stream.Collectors;

public class Mappers {

    public static ArticuloResponse toResponse(Articulo a) {
        return new ArticuloResponse(
            a.getId(), a.getSeccion().getId(), a.getSeccion().getNombre(),
            a.getNombre(), a.getDescripcion(), a.getPrecio(),
            a.getSku(), a.getMarca(), a.getModelo(), a.isActivo()
        );
    }

    public static InventarioResponse toResponse(Inventario i) {
        return new InventarioResponse(
            i.getId(), i.getArticulo().getId(), i.getArticulo().getNombre(), i.getArticulo().getSku(),
            i.getSucursal().getId(), i.getSucursal().getNombre(), i.getStock(), i.getStockMinimo()
        );
    }

    public static VentaResponse toResponse(Venta v) {
        var detalles = v.getDetalles().stream()
            .map(d -> new DetalleVentaResponse(
                d.getId(), d.getArticulo().getId(), d.getArticulo().getNombre(),
                d.getCantidad(), d.getPrecioUnitario(),
                d.getPrecioUnitario().multiply(java.math.BigDecimal.valueOf(d.getCantidad()))
            )).collect(Collectors.toList());
        String clienteNombre = nombreEntidad(v.getCliente().getEntidad());
        return new VentaResponse(
            v.getId(), v.getCliente().getIdEntidad(), clienteNombre,
            v.getFecha(), v.getTotal(), v.getMetodoPago(),
            v.getEstado(), v.getTipoVenta(), detalles
        );
    }

    public static CompraResponse toResponse(Compra c) {
        var detalles = c.getDetalles().stream()
            .map(d -> new DetalleCompraResponse(
                d.getId(), d.getArticulo().getId(), d.getArticulo().getNombre(),
                d.getCantidad(), d.getPrecioUnitario(),
                d.getPrecioUnitario().multiply(java.math.BigDecimal.valueOf(d.getCantidad()))
            )).collect(Collectors.toList());
        String provNombre = nombreEntidad(c.getProveedor().getEntidad());
        return new CompraResponse(
            c.getId(), c.getProveedor().getIdEntidad(), provNombre,
            c.getFecha(), c.getTotal(), c.getEstado(), detalles
        );
    }

    public static ClienteResponse toResponse(Cliente c) {
        Entidad e = c.getEntidad();
        return new ClienteResponse(
            c.getIdEntidad(), nombreEntidad(e), e.getRfc(), e.getEmail(), e.getTelefono(),
            c.isEsMostrador(), c.getCreditoMaximo(), c.getCondicionesPago()
        );
    }

    public static ProveedorResponse toResponse(Proveedor p) {
        Entidad e = p.getEntidad();
        return new ProveedorResponse(
            p.getIdEntidad(), nombreEntidad(e), e.getRfc(), e.getEmail(), e.getTelefono(),
            p.getContacto(), p.getCondicionesPago()
        );
    }

    private static String nombreEntidad(Entidad e) {
        if (e instanceof Persona p) return p.getNombre() + " " + p.getApellido();
        if (e instanceof Empresa em) return em.getRazonSocial();
        return "";
    }
}