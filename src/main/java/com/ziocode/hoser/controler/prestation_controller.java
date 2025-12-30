package com.ziocode.hoser.controler;

import com.ziocode.hoser.model.Prestation;
import com.ziocode.hoser.service_logic.prestation_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/service")
@RestController
public class prestation_controller {

    @Autowired
    private prestation_service service;


    //    API de creation de la prestation
    @PostMapping("/add")
    public ResponseEntity<Prestation> addEmploye(@RequestBody Prestation prestation) {
        Prestation new_Prest = service.creerPrestation(prestation);
        return new ResponseEntity<>(new_Prest, HttpStatus.CREATED);

    }

    @GetMapping("/list")
    public ResponseEntity<List<Prestation>> getAllPrestation() {
        List<Prestation> prestInst = service.listerPrestation();
        return new ResponseEntity<>(prestInst, HttpStatus.OK);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<Prestation> getPById(@PathVariable("id") Long id) {
        Prestation getPbyId = service.findById(id);
        return new ResponseEntity<>(getPbyId, HttpStatus.OK);
    }


//     Modification d'une prestation
    @PutMapping("/update")
    public ResponseEntity<Prestation> updateP(@RequestBody Prestation prestation) {
        Prestation updateP = service.updatePrestation(prestation);
        return new ResponseEntity<>(updateP, HttpStatus.CREATED);
    }


//    Suppression d'une prestation
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteId
    (@PathVariable("id") long id) {
        service.deletePrestation(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}






















