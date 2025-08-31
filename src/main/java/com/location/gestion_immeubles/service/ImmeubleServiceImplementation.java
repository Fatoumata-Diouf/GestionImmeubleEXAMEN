package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.Immeuble;
import com.location.gestion_immeubles.repository.ImmeubleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ImmeubleServiceImplementation implements ImmeubleService {

    private final ImmeubleRepository immeubleRepository;

    public ImmeubleServiceImplementation(ImmeubleRepository immeubleRepository) {
        this.immeubleRepository = immeubleRepository;
    }


    public Page<Immeuble> getAllImmeubles(Pageable pageable) {
        return immeubleRepository.findAll(pageable);
    }


    @Override
    public List<Immeuble> getAllImmeubles() {
        return immeubleRepository.findAll();
    }

    @Override
    public Immeuble getImmeubleById(Long id) {
        Optional<Immeuble> optional = immeubleRepository.findById(id);
        return optional.orElse(null);
    }

    @Override
    public Immeuble saveImmeuble(Immeuble immeuble) {
        return immeubleRepository.save(immeuble);
    }

    @Override
    public void deleteImmeuble(Long id) {
        immeubleRepository.deleteById(id);
    }
}
