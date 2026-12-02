package com.erp.back.services;

import java.util.NoSuchElementException;

//import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.erp.back.dto.VentaRequest;
import com.erp.back.dto.VentaResponse;
import com.erp.back.entidad.Articulo;
import com.erp.back.entidad.Cliente;
import com.erp.back.entidad.DetalleVenta;
import com.erp.back.entidad.Venta;
import com.erp.back.mapper.Mappers;
import com.erp.back.repository.ArticuloRepository;
import com.erp.back.repository.ClienteRepository;
import com.erp.back.repository.VentaRepository;

import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class VentaCrudService {

    private final VentaRepository ventaRepo;
    private final ClienteRepository clienteRepo;
    private final ArticuloRepository articuloRepo;

    public VentaCrudService(VentaRepository v, ClienteRepository c, ArticuloRepository a) {
        this.ventaRepo = v; this.clienteRepo = c; this.articuloRepo = a;
    }

    public Page<VentaResponse> findAll(Pageable p) {
        return ventaRepo.findAll(p).map(Mappers::toResponse);
    }

    public VentaResponse findById(Long id) {
        return Mappers.toResponse(ventaRepo.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Venta " + id)));
    }

    @Transactional
    public VentaResponse create(VentaRequest req) {
        Cliente cliente = clienteRepo.findById(req.clienteId())
            .orElseThrow(() -> new NoSuchElementException("Cliente " + req.clienteId()));

        Venta v = new Venta();
        v.setCliente(cliente);
        v.setMetodoPago(req.metodoPago());
        v.setEstado(req.estado() == null ? "pendiente" : req.estado());
        v.setTipoVenta(req.tipoVenta());
        v.setTotal(req.total());

        for (var d : req.detalles()) {
            Articulo art = articuloRepo.findById(d.articuloId())
                .orElseThrow(() -> new NoSuchElementException("Artículo " + d.articuloId()));
            DetalleVenta det = new DetalleVenta();
            det.setVenta(v);
            det.setArticulo(art);
            det.setCantidad(d.cantidad());
            det.setPrecioUnitario(d.precioUnitario());
            v.getDetalles().add(det);
        }
        return Mappers.toResponse(ventaRepo.save(v));
    }

    @Transactional
    public VentaResponse update(Long id, VentaRequest req) {
        Venta v = ventaRepo.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Venta " + id));
        Cliente cliente = clienteRepo.findById(req.clienteId())
            .orElseThrow(() -> new NoSuchElementException("Cliente " + req.clienteId()));

        v.setCliente(cliente);
        v.setMetodoPago(req.metodoPago());
        v.setEstado(req.estado());
        v.setTipoVenta(req.tipoVenta());
        v.setTotal(req.total());

        v.getDetalles().clear(); // orphanRemoval se encarga
        for (var d : req.detalles()) {
            Articulo art = articuloRepo.findById(d.articuloId())
                .orElseThrow(() -> new NoSuchElementException("Artículo " + d.articuloId()));
            DetalleVenta det = new DetalleVenta();
            det.setVenta(v);
            det.setArticulo(art);
            det.setCantidad(d.cantidad());
            det.setPrecioUnitario(d.precioUnitario());
            v.getDetalles().add(det);
        }
        return Mappers.toResponse(ventaRepo.save(v));
    }

    @Transactional
    public void delete(Long id) {
        if (!ventaRepo.existsById(id)) throw new NoSuchElementException("Venta " + id);
        ventaRepo.deleteById(id);
    }
}