package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.DTO.LocataireInscriptionDTO;
import com.location.gestion_immeubles.entity.Locataire;

import java.util.List;
import java.util.Optional;

public interface LocataireService {

    List<Locataire> findAll();
    Optional<Locataire> findByEmail(String email);
    Locataire getById(Long id);
    Locataire create(Locataire locataire);
    Locataire update(Long id, Locataire locataire);
    void delete(Long id);

    Locataire register(LocataireInscriptionDTO dto);

    Locataire getCurrentLocataire();
}
