package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.Paiement;
import com.location.gestion_immeubles.repository.PaiementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaiementService {

    private final PaiementRepository paiementRepository;

    public PaiementService(PaiementRepository paiementRepository) {
        this.paiementRepository = paiementRepository;
    }

    public List<Paiement> findAll() {
        return paiementRepository.findAll();
    }

    public Paiement save(Paiement paiement) {
        return paiementRepository.save(paiement);
    }


}
