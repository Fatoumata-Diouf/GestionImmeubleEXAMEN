package com.location.gestion_immeubles.controller;

import com.location.gestion_immeubles.DTO.LocataireInscriptionDTO;
import com.location.gestion_immeubles.entity.Locataire;
import com.location.gestion_immeubles.service.LocataireService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/locataires")
@RequiredArgsConstructor
public class LocataireController {

    private final LocataireService locataireService;


    @GetMapping
    public String listeLocataires(Model model) {
        model.addAttribute("locataires", locataireService.findAll());
        return "listelocataire";
    }


    @GetMapping("/inscription")
    public String formInscription(Model model) {
        model.addAttribute("locataireDto", new LocataireInscriptionDTO());
        return "inscriptionlocataire";
    }


    @PostMapping("/inscription")
    public String inscrireLocataire(@ModelAttribute("locataireDto") LocataireInscriptionDTO dto,
                                    RedirectAttributes redirectAttributes) {
        try {
            locataireService.register(dto);
            redirectAttributes.addFlashAttribute("success", "Locataire inscrit avec succès !");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/locataires/inscription";
        }
        return "redirect:/locataires";
    }


    @GetMapping("/modifier/{id}")
    public String formModifier(@PathVariable Long id, Model model) {
        Locataire locataire = locataireService.getById(id);
        model.addAttribute("locataire", locataire);
        return "modifierlocataire";
    }


    @PostMapping("/modifier/{id}")
    public String modifierLocataire(@PathVariable Long id,
                                    @ModelAttribute("locataire") Locataire locataire,
                                    RedirectAttributes redirectAttributes) {
        try {
            locataireService.update(id, locataire);
            redirectAttributes.addFlashAttribute("success", "Locataire modifié avec succès !");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/locataires";
    }


    @GetMapping("/supprimer/{id}")
    public String supprimerLocataire(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        locataireService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Locataire supprimé !");
        return "redirect:/locataires";
    }
}
