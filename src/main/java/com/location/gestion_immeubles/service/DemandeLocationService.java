package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.DemandeLocation;
import com.location.gestion_immeubles.entity.Locataire;
import com.location.gestion_immeubles.repository.DemandeLocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DemandeLocationService {
    private final DemandeLocationRepository demandeRepo;

    public DemandeLocationService(DemandeLocationRepository demandeRepo) {
        this.demandeRepo = demandeRepo;
    }

    public DemandeLocation save(DemandeLocation demande) {
        return demandeRepo.save(demande);
    }

    public List<DemandeLocation> findAll() {
        return demandeRepo.findAll();
    }

    public List<DemandeLocation> findByLocataire(Locataire locataire) {
        return demandeRepo.findByLocataire(locataire);
    }

    public DemandeLocation findById(Long id) {
        return demandeRepo.findById(id).orElse(null);
    }

}
