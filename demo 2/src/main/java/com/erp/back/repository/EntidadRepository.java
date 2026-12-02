package com.erp.back.repository;

import com.erp.back.entidad.*;
import com.erp.back.enums.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EntidadRepository extends JpaRepository<Entidad, UUID> {
    Optional<Entidad> findByRfc(String rfc);
    Optional<Entidad> findByEmail(String email);
    List<Entidad> findByActivoTrue();

    // Para "tipo" usamos TYPE(...) porque es la columna discriminadora
    @Query("SELECT e FROM Entidad e WHERE TYPE(e) = Persona")
    List<Entidad> findAllPersonas();

    @Query("SELECT e FROM Entidad e WHERE TYPE(e) = Empresa")
    List<Entidad> findAllEmpresas();

    default List<Entidad> searchByTipo(Tipo tipo) {
        return tipo == Tipo.FISICA ? findAllPersonas() : findAllEmpresas();
    }

    @Query("SELECT e FROM Entidad e WHERE e.telefono = :tel")
    List<Entidad> findByTelefono(@Param("tel") String tel);
}