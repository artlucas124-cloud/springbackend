package com.ziocode.hoser.model;


/**
 * Gestion de la classe Centrale Metier
 */


import com.ziocode.hoser.Enum.Categorie;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


/*
@PrePersist sert à
        exécuter automatiquement du code
        juste avant qu’une entité soit
        enregistrée pour la première fois en base de donnée*/

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="prestation")

public class Prestation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "Titre")
    private String titre;

    @Column(name = "Description")
    private String description;

    @Column(name = "DateCreation")
    private LocalDate datecreation;

    @Column(name = "Categorie")
    @Enumerated(EnumType.STRING)
    private Categorie categorie;

    private String imageUrl;

//    @PrePersist
//    public void oncreate(){
//        this.datecreation=LocalDate.now();
//    }
}
