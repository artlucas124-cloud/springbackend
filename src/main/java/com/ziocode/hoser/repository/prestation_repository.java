package com.ziocode.hoser.repository;


/**
 * Gestion de l'intercation du service et de la base de donnes
 */


import com.ziocode.hoser.model.Prestation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;




//  Le repository permettant l'accès aux données de l'entité Prestation.
public interface prestation_repository extends JpaRepository<Prestation, Long>{

    Optional<Prestation> findPrestationById(Long id);
}
