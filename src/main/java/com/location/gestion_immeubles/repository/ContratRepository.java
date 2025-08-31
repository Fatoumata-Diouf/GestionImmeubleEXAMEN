package com.location.gestion_immeubles.repository;

import com.location.gestion_immeubles.entity.Contrat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContratRepository extends JpaRepository<Contrat, Long> {
    List<Contrat> findByLocataireId(Long locataireId);
}
