package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erp.back.entidad.Articulo;

public interface ArticuloRepository   extends JpaRepository<Articulo, Long> {}