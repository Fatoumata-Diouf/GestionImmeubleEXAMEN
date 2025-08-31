package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.Contrat;
import com.location.gestion_immeubles.repository.ContratRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContratService {

    private final ContratRepository contratRepository;

    public ContratService(ContratRepository contratRepository) {
        this.contratRepository = contratRepository;
    }

    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }

    public List<Contrat> getContratsByLocataire(Long locataireId) {
        return contratRepository.findByLocataireId(locataireId);
    }

    public Contrat save(Contrat contrat) {
        return contratRepository.save(contrat);
    }

    public Contrat findById(Long id) {
        return contratRepository.findById(id).orElse(null);
    }

}
