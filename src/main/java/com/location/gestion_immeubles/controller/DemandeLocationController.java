package com.location.gestion_immeubles.controller;

import com.location.gestion_immeubles.entity.DemandeLocation;
import com.location.gestion_immeubles.entity.Locataire;
import com.location.gestion_immeubles.entity.UniteLocation;
import com.location.gestion_immeubles.service.DemandeLocationService;
import com.location.gestion_immeubles.service.LocataireService;
import com.location.gestion_immeubles.service.UniteLocationService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/demandes")
public class DemandeLocationController {

    private final DemandeLocationService demandeService;
    private final UniteLocationService uniteService;
    private final LocataireService locataireService;

    public DemandeLocationController(DemandeLocationService demandeService,
                                     UniteLocationService uniteService,
                                     LocataireService locataireService) {
        this.demandeService = demandeService;
        this.uniteService = uniteService;
        this.locataireService = locataireService;
    }


    @GetMapping("/nouvelle")
    public String nouvelleDemande(Model model) {
        model.addAttribute("demande", new DemandeLocation());
        model.addAttribute("unites", uniteService.getAllUnites());
        return "demandeform";
    }

    @PostMapping("/nouvelle")
    public String envoyerDemande(@ModelAttribute("demande") DemandeLocation demande,
                                 @RequestParam("uniteLocationId") Long uniteLocationId,
                                 Authentication authentication) {


        String email = authentication.getName();
        Locataire locataire = locataireService.getCurrentLocataire();
        if (locataire == null) {
            throw new IllegalStateException("Locataire introuvable pour l'email: " + email);
        }

        UniteLocation unite = uniteService.getUniteById(uniteLocationId);
        if (unite == null) {
            throw new IllegalArgumentException("Unité inexistante: " + uniteLocationId);
        }

        demande.setLocataire(locataire);
        demande.setUniteLocation(unite);
        demande.setDateDemande(java.time.LocalDateTime.now());

        demandeService.save(demande);
        return "redirect:/demandes/mes";
    }

    @GetMapping("/mes")
    public String listDemandesLocataire(Model model, Authentication authentication) {
        String email = authentication.getName();
        Locataire locataire = locataireService.getCurrentLocataire();
        List<DemandeLocation> demandes = demandeService.findByLocataire(locataire);
        model.addAttribute("demandes", demandes);
        return "demandeslistelocataire";
    }

    @GetMapping("/admin")
    public String listDemandesAdmin(Model model) {
        List<DemandeLocation> demandes = demandeService.findAll();
        model.addAttribute("demandes", demandes);
        return "demandeslisteadmin";
    }

    @PostMapping("/admin/{id}/toggle")
    public String toggleDemande(@PathVariable Long id) {
        DemandeLocation demande = demandeService.findById(id);
        if (demande != null) {
            demande.setTraite(!demande.isTraite());
            demandeService.save(demande);
        }
        return "redirect:/demandes/admin";
    }



}
