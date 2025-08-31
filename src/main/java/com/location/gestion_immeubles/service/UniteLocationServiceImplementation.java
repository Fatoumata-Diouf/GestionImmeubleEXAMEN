package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.UniteLocation;
import com.location.gestion_immeubles.repository.UniteLocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniteLocationServiceImplementation implements UniteLocationService {

    private final UniteLocationRepository uniteLocationRepository;

    public UniteLocationServiceImplementation(UniteLocationRepository uniteLocationRepository) {
        this.uniteLocationRepository = uniteLocationRepository;
    }

    @Override
    public List<UniteLocation> getAllUnites() {
        return uniteLocationRepository.findAll();
    }

    @Override
    public List<UniteLocation> getUnitesByImmeubleId(Long id) {
        return uniteLocationRepository.findByImmeubleId(id);
    }

    @Override
    public UniteLocation getUniteById(Long UniteId) {
        return uniteLocationRepository.findById(UniteId).orElse(null);
    }

    @Override
    public UniteLocation saveUnite(UniteLocation uniteLocation) {
        return uniteLocationRepository.save(uniteLocation);
    }

    @Override
    public void deleteUnite(Long UniteId) {
        uniteLocationRepository.deleteById(UniteId);
    }


    public List<UniteLocation> findByPieces(Integer pieces) {
        return uniteLocationRepository.findByPieces(pieces);
    }



}
