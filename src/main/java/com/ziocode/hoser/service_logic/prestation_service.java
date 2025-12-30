package com.ziocode.hoser.service_logic;


/**
 * Gestion du service de la classe Centrale
 */

import com.ziocode.hoser.Exceptions.PrestationNotFoundException;
import com.ziocode.hoser.model.Prestation;
import com.ziocode.hoser.repository.prestation_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class prestation_service {

    @Autowired
    private prestation_repository repo;




/* creation d'une prestation

     on creer une prestation et on appelle l'objet Prestation
     qu'on instancie
     ENSUITE ON APPELE LE REPO et on stocke l'objet client dans la BD*/

    public Prestation creerPrestation(Prestation prestation) {
        return repo.save(prestation);
    }

    //     retourner la liste des Prestation
    public List<Prestation> listerPrestation() {
        return repo.findAll();
    }

    public Prestation updatePrestation(Prestation prestation) {
        if (!repo.existsById(prestation.getId())) {
            throw new RuntimeException("Prestation not found");
        }
        return repo.save(prestation);
    }


//     Lister les prestation par leur id //
    public Prestation findById(Long id){
        return repo.findPrestationById(id).orElseThrow(() -> new
                PrestationNotFoundException
                ("prestation " + id + " non trouvee"));
    }


//    suppression d'une prestation
    public void deletePrestation(Long id) {
        if (!repo.existsById(id)) {
            throw new PrestationNotFoundException("La prestation avec l'id " + id + " n'existe pas");
        }
        repo.deleteById(id);
    }








}
