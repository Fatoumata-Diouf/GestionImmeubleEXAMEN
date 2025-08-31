package com.location.gestion_immeubles.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(
        name = "locataires",
        uniqueConstraints = @UniqueConstraint(name = "uk_locataire_email", columnNames = "email")
)
public class Locataire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nom;

    @Column(nullable = false)
    private String email;


    @Column(name = "password_hash", nullable = false)
    private String motdepasse;


    private String telephone;

    @Column(nullable = false)
    private String role = "ROLE_USER";


    @OneToMany(mappedBy = "locataire", cascade = CascadeType.ALL)
    private List<DemandeLocation> demandes;



    @OneToMany(mappedBy = "locataire")
    private List<Contrat> contrats = new ArrayList<>();


}
