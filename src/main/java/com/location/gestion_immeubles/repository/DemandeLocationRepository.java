package com.location.gestion_immeubles.repository;

import com.location.gestion_immeubles.entity.DemandeLocation;
import com.location.gestion_immeubles.entity.Locataire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DemandeLocationRepository extends JpaRepository<DemandeLocation, Long> {
    List<DemandeLocation> findByLocataire(Locataire locataire);
}
