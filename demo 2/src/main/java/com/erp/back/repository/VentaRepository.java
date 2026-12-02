package com.erp.back.repository;

import org.springframework.boot.data.autoconfigure.web.DataWebProperties.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.dto.VentaResponse;
import com.erp.back.entidad.Venta;

public interface VentaRepository      extends JpaRepository<Venta, Long> {}

