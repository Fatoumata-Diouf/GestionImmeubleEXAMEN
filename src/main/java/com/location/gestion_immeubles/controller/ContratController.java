package com.location.gestion_immeubles.controller;

import com.location.gestion_immeubles.entity.*;
import com.location.gestion_immeubles.service.ContratService;
import com.location.gestion_immeubles.service.DemandeLocationService;
import com.location.gestion_immeubles.service.LocataireService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/contrats")
public class ContratController {

    private final ContratService contratService;
    private final DemandeLocationService demandeLocationService;
    private final LocataireService locataireService;

    public ContratController(ContratService contratService, DemandeLocationService demandeLocationService,   LocataireService locataireService) {
        this.contratService = contratService;
        this.demandeLocationService = demandeLocationService;
        this.locataireService = locataireService;
    }


    @GetMapping("/nouveau/{demandeId}")
    public String formContrat(@PathVariable Long demandeId, Model model) {
        DemandeLocation demande = demandeLocationService.findById(demandeId);
        if (demande == null) {
            throw new RuntimeException("Demande introuvable");
        }


        Contrat contrat = new Contrat();
        contrat.setLocataire(demande.getLocataire());
        contrat.setUnite(demande.getUniteLocation());

        model.addAttribute("contrat", contrat);
        model.addAttribute("demandeId", demandeId);
        return "ajoutcontratformulaire";
    }

    @PostMapping("/nouveau")
    public String creerContrat(@ModelAttribute Contrat contrat, @RequestParam Long demandeId) {
        // Récupérer la demande de location
        DemandeLocation demande = demandeLocationService.findById(demandeId);
        if (demande == null) {
            throw new RuntimeException("Demande introuvable");
        }


        contrat.setLocataire(demande.getLocataire());
        contrat.setUnite(demande.getUniteLocation());


        List<Paiement> paiements = new ArrayList<>();
        LocalDate date = contrat.getDateDebut();
        while (!date.isAfter(contrat.getDateFin())) {
            Paiement p = new Paiement();
            p.setContrat(contrat);
            p.setMontant(contrat.getMontantMensuel());
            p.setDateEcheance(date);
            p.setStatut(StatutPaiement.NON_PAYE);
            paiements.add(p);
            date = date.plusMonths(1);
        }
        contrat.setPaiements(paiements);


        contratService.save(contrat);

        return "redirect:/contrats/detail/" + contrat.getId();
    }

    @GetMapping("/detail/{id}")
    public String detailContrat(@PathVariable Long id, Model model) {
        Contrat contrat = contratService.findById(id);
        if (contrat == null) {
            throw new RuntimeException("Contrat introuvable");
        }
        model.addAttribute("contrat", contrat);

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            model.addAttribute("urlRetour", "/demandes/admin");
        } else {
            model.addAttribute("urlRetour", "/contrats"); // accessible aux ROLE_USER
        }

        return "contratdetails";
    }

    @GetMapping
    public String mesContrats(Model model, Principal principal) {
        // Récupérer l’utilisateur connecté (email = username dans Spring Security)
        String email = principal.getName();
        Locataire locataire = locataireService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Locataire introuvable"));


        List<Contrat> contrats = contratService.getContratsByLocataire(locataire.getId());

        model.addAttribute("contrats", contrats);
        return "mescontrats";
    }
}
