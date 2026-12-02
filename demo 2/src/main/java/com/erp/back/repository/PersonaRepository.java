package com.erp.back.repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.erp.back.entidad.Persona;



import java.util.UUID;


public interface PersonaRepository    extends JpaRepository<Persona, UUID> {}
