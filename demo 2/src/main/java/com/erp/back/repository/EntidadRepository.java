package com.erp.back.repository;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Optional;

import org.hibernate.mapping.List;
import org.hibernate.validator.constraints.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.NoRepositoryBean;


import com.erp.back.entidad.Entidad;
import com.erp.back.enums.Tipo;

//@Repository  supongo que no es nesesario porque la extencion ya lo tiene
@NoRepositoryBean  // evita crear una instancia de este repo, es para que pueda heredar
public interface EntidadRepository<T> extends JpaRepository<T, UUID> {

    Optional<T> findById(java.util.UUID id);

    <S extends T> S save(S entity); 

    Entidad findByEmailAddress(String email);
 
    //? son CRUD metods , viened e CRUDrepository


     @Query("SELECT e FROM Entidades") //jpql
    Collection<Entidad> getAllEntidades();




    @NativeQuery("Select * FROM Entidades WHERE rfc =?1")
    Entidad encontrarPorRfc(String rfc);

   
    @NativeQuery("Select activo from Entidades WHERE id =?1")
    Entidad esActivo(UUID uudi);

    
    @NativeQuery("Select * from Entidades WHERE fecha_cracion = ?1")
    Entidad encontrarPorFecha(LocalDate fecha);
    
    @NativeQuery("SELECT * FROM Entidades WHERE email = ?1")
    Entidad findByEmail(String email);

 

    String searchByRFC(String rfc);
    @NativeQuery ("Select * from Entidades WHERE tipo = ?1")
    List searchByTipo(Tipo tipo);


    @NativeQuery ("Select * from Entidades WHERE telefono = ?1")
    Entidad searchByTel(Integer tel);



    //Ver ejemplo de paginacion para Articulos :  


//     Example 8. Declare native count queries for pagination at the query method by using @NativeQuery
// public interface UserRepository extends JpaRepository<User, Long> {

//   @NativeQuery(value = "SELECT * FROM USERS WHERE LASTNAME = ?1",
//     countQuery = "SELECT count(*) FROM USERS WHERE LASTNAME = ?1")
//   Page<User> findByLastname(String lastname, Pageable pageable);
// }


    


}
