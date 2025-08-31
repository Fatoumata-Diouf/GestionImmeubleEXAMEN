package com.location.gestion_immeubles.controller;

import com.location.gestion_immeubles.entity.Immeuble;
import com.location.gestion_immeubles.entity.UniteLocation;
import com.location.gestion_immeubles.repository.UniteLocationRepository;
import com.location.gestion_immeubles.service.ImmeubleService;
import com.location.gestion_immeubles.service.UniteLocationService;
import com.location.gestion_immeubles.service.UniteLocationServiceImplementation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.location.gestion_immeubles.repository.ImmeubleRepository;


import java.util.List;



@Controller
@RequestMapping("/unites")
public class UniteLocationController {

    private final UniteLocationService uniteLocationService;
    private final ImmeubleService immeubleService;
    private final UniteLocationServiceImplementation uniteLocationServiceImplementation;

    public UniteLocationController(UniteLocationService uniteLocationService, ImmeubleService immeubleService, UniteLocationServiceImplementation uniteLocationServiceImplementation) {
        this.uniteLocationService = uniteLocationService;
        this.immeubleService = immeubleService;
        this.uniteLocationServiceImplementation = uniteLocationServiceImplementation;
    }


    @GetMapping
    public String listeUnites(Model model) {
        List<UniteLocation> unites = uniteLocationService.getAllUnites();
        model.addAttribute("unites", unites);
        return "uniteslocation";
    }

    @GetMapping("/modernes")
    public String listeUnitesClients(@RequestParam(required = false) Integer pieces, Model model) {
        List<UniteLocation> unites;

        if (pieces != null) {

            unites = uniteLocationServiceImplementation.findByPieces(pieces);
        } else {

            unites = uniteLocationService.getAllUnites();
        }

        model.addAttribute("unites", unites);
        model.addAttribute("pieces", pieces);
        return "unitesModernes";
    }





    // Liste par immeuble
    @GetMapping("/immeuble/{id}")
    public String listeParImmeuble(@PathVariable Long id, Model model) {
        Immeuble immeuble = immeubleService.getImmeubleById(id);
        List<UniteLocation> unites = uniteLocationService.getUnitesByImmeubleId(id);
        model.addAttribute("immeuble", immeuble);
        model.addAttribute("unites", unites);
        return "unitesparimmeubles";
    }

    // Formulaire ajout d'une unité
    @GetMapping("/ajouter")
    public String formAjouter(Model model) {
        UniteLocation unite = new UniteLocation();
        List<Immeuble> immeubles = immeubleService.getAllImmeubles();

        model.addAttribute("unite", unite);
        model.addAttribute("immeubles", immeubles);

        return "formajouterunite";
    }

    // Sauvegarde d'une unité
    @PostMapping("/save")
    public String saveUnite(@ModelAttribute UniteLocation uniteLocation) {
        Long immeubleId = uniteLocation.getImmeuble().getId();
        Immeuble immeuble = immeubleService.getImmeubleById(immeubleId);
        uniteLocation.setImmeuble(immeuble);
        uniteLocationService.saveUnite(uniteLocation);

        return "redirect:/unites/immeuble/" + immeuble.getId();
    }


    @GetMapping("/modifier/{UniteId}")
    public String formModifier(@PathVariable Long UniteId, Model model) {
        UniteLocation unite = uniteLocationService.getUniteById(UniteId);
        if (unite == null) {
            return "redirect:/unites";
        }
        List<Immeuble> immeubles = immeubleService.getAllImmeubles();
        model.addAttribute("unite", unite);
        model.addAttribute("immeubles", immeubles);
        return "formajouterunite"; // on réutilise le même formulaire
    }

    @PostMapping("/modifier")
    public String modifierUnite(@ModelAttribute UniteLocation uniteLocation) {
        System.out.println("🟢 ID reçu = " + uniteLocation.getUniteId());

        if (uniteLocation.getImmeuble() != null && uniteLocation.getImmeuble().getId() != null) {
            Immeuble immeuble = immeubleService.getImmeubleById(uniteLocation.getImmeuble().getId());
            uniteLocation.setImmeuble(immeuble);
        }

        uniteLocationService.saveUnite(uniteLocation);
        return "redirect:/unites/immeuble/" + uniteLocation.getImmeuble().getId();
    }



    // Suppression d'une unité
    @GetMapping("/supprimer/{uniteId}")
    public String supprimer(@PathVariable Long uniteId) {
        UniteLocation unite = uniteLocationService.getUniteById(uniteId);
        if (unite != null) {
            Long immeubleId = unite.getImmeuble().getId();
            uniteLocationService.deleteUnite(uniteId);
            return "redirect:/unites/immeuble/" + immeubleId;
        }
        return "redirect:/unites";
    }
}