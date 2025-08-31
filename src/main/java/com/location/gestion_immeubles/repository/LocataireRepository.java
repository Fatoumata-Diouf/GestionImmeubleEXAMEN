package com.location.gestion_immeubles.repository;

import com.location.gestion_immeubles.entity.Locataire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LocataireRepository extends JpaRepository<Locataire, Long> {
    Optional<Locataire> findByEmail(String email);
    boolean existsByEmail(String email);
}

