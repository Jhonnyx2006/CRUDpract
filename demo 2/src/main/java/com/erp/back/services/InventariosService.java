package com.erp.back.services;

import java.util.Collection;

import com.erp.back.entidad.Inventarios;
import com.erp.back.repository.InventariosRepository;

@Service(name="inventariosService")
public class InventariosService {

    private final InventariosRepository inventariosRepository;

    InventariosService(InventariosRepository inventariosRepository) {
            this.inventariosRepository = inventariosRepository;
        }

    public Collection<Inventarios> getAllInventarios() {
        return inventariosRepository.getAllInventarios();
    }

    public Collection<Inventarios> searchById(Integer idInventarios) {
        return inventariosRepository.buscaroPorId(idInventarios);
    }

    public Collection<Inventarios> searchByArticulo(Integer idArticulo) {
        return inventariosRepository.buscarPorArticulo(Articulo)
    }

    public Collection<Inventarios> searchBySucursal(Integer idSucursal) {
        return inventariosRepository.buscarPorSucursal(Sucursal)
    }

    public Collection<Inventarios> searchByStockBajo(){
        return inventariosRepository.buscarPorStockBajo();
    }
}
