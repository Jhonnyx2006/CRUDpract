package com.erp.back.services;

import java.util.Collection;
import java.util.Optional;
import java.util.UUID;

import org.hibernate.mapping.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erp.back.entidad.Entidad;
import com.erp.back.enums.Tipo;
import com.erp.back.repository.EntidadRepository;

@Service("entidadService")
public  class EntidadService {

// no puedes "autowire" a primitimos ni a arreglos 

    //satisface al dependencia sin modificar la configuracion 


    private final  EntidadRepository<Entidad> entidadRepository;


 
    //? injecion de dependencias 
    EntidadService(EntidadRepository<Entidad> entidadRepository) {
        this.entidadRepository = entidadRepository;
    }


    public Collection<Entidad> getAllEntidades() {
        return entidadRepository.getAllEntidades();
    } //? supongo que esatas como tal no se usartan y solos seran la "ayuda" de los subtipos 
//paginar 


    public Optional<Entidad> searchById(UUID id){
        return entidadRepository.findById(id);
    }

    public Entidad searchByRFC(String rfc){
        return entidadRepository.encontrarPorRfc(rfc);
    }


    public  Entidad searchByEmailAddress(String email){
        return  entidadRepository.findByEmailAddress(email);
    }

     public  Entidad searchByEmail(String email){
        return  entidadRepository.findByEmail(email);
    }

    public List searchByTipo(Tipo tipo){
        return entidadRepository.searchByTipo(tipo);
    }

    public Entidad searchByTel(Integer tel){
        return entidadRepository.searchByTel(tel);
    }

    







    

    //   public Entidad insertEntidad(String tipo, String rfc, String email, Integer telefono){ //la puedo llaamr aasi sin ID ?  ge ero el ID y spread> 
    //     return entidadRepository.insertEntidad( tipo,  rfc,  email,  telefono);

    // }


    

    
}






// }-- Entidad proveedor (moral)
// INSERT INTO Entidades (tipo, rfc, email, telefono) 
// VALUES ('moral', 'ABC123456XYZ', 'ventas@proveedor.com', '555-0101');
