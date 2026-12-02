package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.DetalleVenta;

public interface DetalleVentaRepository  extends JpaRepository<DetalleVenta, Long> {}