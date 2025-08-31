package com.location.gestion_immeubles.repository;

import com.location.gestion_immeubles.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}
