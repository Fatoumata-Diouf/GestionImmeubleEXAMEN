package com.location.gestion_immeubles.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@Table(name = "unite_location")
public class UniteLocation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "unite_id")
    private Long uniteId;
    private String numero;
    private double surface;
    private int pieces;
    private double loyer;
    private String statut;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "immeuble_id")
    private Immeuble immeuble;

    @OneToMany(mappedBy = "uniteLocation", cascade = CascadeType.ALL)
    private List<DemandeLocation> demandes;


}
