package com.location.gestion_immeubles.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity

public class DemandeLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroDemande;

    private String message;

    private LocalDateTime dateDemande;



    @ManyToOne
    @JoinColumn(name = "locataire_id")
    private Locataire locataire;

    @ManyToOne
    @JoinColumn(name = "unite_location_id")
    private UniteLocation uniteLocation;

    private boolean traite = false;
}
