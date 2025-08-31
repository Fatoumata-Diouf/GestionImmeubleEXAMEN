package com.location.gestion_immeubles.service;
import com.location.gestion_immeubles.DTO.LocataireInscriptionDTO;
import com.location.gestion_immeubles.entity.Locataire;
import com.location.gestion_immeubles.repository.LocataireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class LocataireServiceImplementation implements LocataireService {

    private final LocataireRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<Locataire> findAll() {
        return repository.findAll();
    }

    @Override
    public Locataire getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Locataire introuvable id=" + id));
    }

    @Override
    public Locataire create(Locataire locataire) {

        if (repository.existsByEmail(locataire.getEmail())) {
            throw new IllegalArgumentException("Email déjà utilisé");
        }
        return repository.save(locataire);
    }

    @Override
    public Locataire update(Long id, Locataire locataire) {
        Locataire existing = getById(id);
        existing.setNom(locataire.getNom());
        existing.setTelephone(locataire.getTelephone());

        if (!existing.getEmail().equals(locataire.getEmail())) {
            if (repository.existsByEmail(locataire.getEmail())) {
                throw new IllegalArgumentException("Email déjà utilisé");
            }
            existing.setEmail(locataire.getEmail());
        }

        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Locataire register(LocataireInscriptionDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Un compte existe déjà avec cet email.");
        }
        Locataire l = Locataire.builder()
                .nom(dto.getNom())
                .email(dto.getEmail())
                .telephone(dto.getTelephone())
                .motdepasse(passwordEncoder.encode(dto.getMotdepasse()))
                .role("ROLE_USER")
                .build();
        return repository.save(l);
    }

    @Override
    public Locataire getCurrentLocataire() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return repository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Locataire non trouvé : " + email));
    }

    public Optional<Locataire> findByEmail(String email) {
        return repository.findByEmail(email);
    }
}
