package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Sucursal;

public interface SucursalRepository   extends JpaRepository<Sucursal, Long> {}