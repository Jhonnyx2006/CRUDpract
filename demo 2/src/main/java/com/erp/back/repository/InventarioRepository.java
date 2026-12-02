package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Inventario;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {}
