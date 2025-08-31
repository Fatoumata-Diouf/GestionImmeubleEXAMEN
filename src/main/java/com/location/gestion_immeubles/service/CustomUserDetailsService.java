package com.location.gestion_immeubles.service;

import com.location.gestion_immeubles.entity.Locataire;
import com.location.gestion_immeubles.repository.LocataireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private LocataireRepository locataireRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Locataire locataire = locataireRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Locataire non trouvé avec email: " + email));


        return User
                .withUsername(locataire.getEmail())
                .password(locataire.getMotdepasse())
                .authorities(locataire.getRole())
                .build();
    }
}
