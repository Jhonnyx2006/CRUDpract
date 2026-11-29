package com.erp.back.services;


@Service
public class DetaleComprasService {

    private final DetalleComprasRepository detalleComprasRepository;

    public DetalleComprasService(DetalleComprasRepository detalleComprasRepository) {
        this.detalleComprasRepository = detalleComprasRepository;
    }

    public Collection<DetalleCompras> getAllDetalleCompras() {
        return repository.getAllDetalleCompras();
    }

    public Collection<DetalleCompras> searchByCompra(Integer idCompra) {
        return detalleComprasRepository.buscarPorCompra(idCompra);
    }

    public Collection<DetalleCompras> searchByArticulo(Integer idArticulo) {
        return detalleComprasRepository.buscarPorArticulo(idArticulo);
    }

    public Collection<DetalleCompras> searchByCantidad(Integer cantidad) {
        return detalleComprasRepository.buscarPorCantidad(cantidad);
    }

    public Collection<DetalleCompras> searchByRangoDePrecio(BigDecimal minimo, BigDecimal maximo) {
        return detalleComprasRepository.buscarPorRangoDePrecio(minimo, maximo);
    }

}
