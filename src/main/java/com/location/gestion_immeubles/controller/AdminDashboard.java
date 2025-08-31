package com.location.gestion_immeubles.controller;

import com.location.gestion_immeubles.entity.Contrat;
import com.location.gestion_immeubles.entity.Paiement;
import com.location.gestion_immeubles.entity.StatutPaiement;
import com.location.gestion_immeubles.repository.*;
import com.location.gestion_immeubles.service.ContratService;
import com.location.gestion_immeubles.service.LocataireService;
import com.location.gestion_immeubles.service.PaiementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class AdminDashboard {

    private final ContratService contratService;
    private final PaiementService paiementService;
    @Autowired
    private PaiementRepository paiementRepository;
    @Autowired
    private ContratRepository contratRepository;
    @Autowired
    private LocataireRepository locataireRepository;

    @Autowired
    private DemandeLocationRepository demandeLocationRepository;
    @Autowired
    private ImmeubleRepository immeubleRepository;
    @Autowired
    private UniteLocationRepository uniteLocationRepository;



    public AdminDashboard(ContratService contratService, PaiementService paiementService) {
        this.contratService = contratService;
        this.paiementService = paiementService;
    }

    @GetMapping("/admin/dashboard")
    public String dashboard() {
        return "AdminDashboard";
    }


    @GetMapping("/admin/contrats")
    public String listeContrats(Model model) {
        List<Contrat> contrats = contratService.findAll();
        model.addAttribute("contrats", contrats);
        return "listecontrat";
    }

    @GetMapping("/admin/actions")
    public String actions () {

        return "actionadmin";
    }


    @GetMapping("/admin/paiements")
    public String listePaiements(Model model) {
        List<Paiement> paiements = paiementService.findAll();
        model.addAttribute("paiements", paiements);
        return "listepaiement";
    }

    @GetMapping("/paiements/modifier/{id}")
    public String modifierPaiementForm(@PathVariable Long id, Model model) {
        Paiement paiement = paiementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));
        model.addAttribute("paiement", paiement);
        return "modifierpaiement";
    }

    @PostMapping("/paiements/modifier")
    public String modifierPaiementSubmit(@ModelAttribute Paiement paiementForm) {
        Paiement paiement = paiementRepository.findById(paiementForm.getId())
                .orElseThrow(() -> new RuntimeException("Paiement introuvable"));

        paiement.setDateEcheance(paiementForm.getDateEcheance());
        paiement.setDatePaiement(paiementForm.getDatePaiement());
        paiement.setStatut(paiementForm.getStatut());

        paiementRepository.save(paiement);


        Contrat contrat = paiement.getContrat();
        if (contrat != null) {
            contrat.setDernierPaiement(paiement.getDatePaiement());
            contrat.setStatutPaiementGlobal(
                    paiement.getStatut() == StatutPaiement.PAYE ? "À jour" : "EN_RETARD"
            );
            contratRepository.save(contrat);
        }

        return "redirect:/admin/paiements";


    }


    @GetMapping("/admin/statistiques")
    public String statistiques(Model model) {
        long totalLocataires = locataireRepository.count();
        long totalDemandes = demandeLocationRepository.count();
        long totalImmeubles = immeubleRepository.count();
        long totalUnites = uniteLocationRepository.count();

        model.addAttribute("totalLocataires", totalLocataires);
        model.addAttribute("totalDemandes", totalDemandes);
        model.addAttribute("totalImmeubles", totalImmeubles);
        model.addAttribute("totalUnites", totalUnites);

        return "adminStatistiques";
    }


}
