package com.location.gestion_immeubles.entity;

import jakarta.persistence.*;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "immeuble")
public class Immeuble {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String adresse;
    private String description;
    private Integer nombreUnites;
    private String equipements;

    @OneToMany(mappedBy = "immeuble", cascade = CascadeType.ALL)
    private List<UniteLocation> unites;
}
