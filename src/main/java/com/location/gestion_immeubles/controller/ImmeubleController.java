package com.location.gestion_immeubles.controller;

import com.location.gestion_immeubles.entity.Immeuble;
import com.location.gestion_immeubles.service.ImmeubleService;
import com.location.gestion_immeubles.service.ImmeubleServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/immeubles")
public class ImmeubleController {

    @Autowired
    private ImmeubleService immeubleService;
    @Autowired
    private ImmeubleServiceImplementation immeubleServiceImplementation;

    @GetMapping
    public String listeImmeubles(Model model,
                                 @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "2") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Immeuble> pageImmeubles = immeubleServiceImplementation.getAllImmeubles(pageable);

        model.addAttribute("immeubles", pageImmeubles.getContent());
        model.addAttribute("currentPage", pageImmeubles.getNumber());
        model.addAttribute("totalPages", pageImmeubles.getTotalPages());

        return "listeimmeubles";
    }

    @GetMapping("/ajouter")
    public String formAjout(Model model) {
        model.addAttribute("immeuble", new Immeuble());
        return "formajouterimmeuble";
    }

    @GetMapping("/modernes")
    public String listeModernes(Model model,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "2") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Immeuble> pageImmeubles = immeubleServiceImplementation.getAllImmeubles(pageable);

        model.addAttribute("immeubles", pageImmeubles.getContent());
        model.addAttribute("currentPage", pageImmeubles.getNumber());
        model.addAttribute("totalPages", pageImmeubles.getTotalPages());

        return "immeublesModerne";
    }

    @PostMapping("/sauver")
    public String saveImmeuble(@ModelAttribute Immeuble immeuble) {
        if (immeuble.getNombreUnites() == null || immeuble.getNombreUnites() < 0) {
            immeuble.setNombreUnites(0);
        }
        immeubleService.saveImmeuble(immeuble);
        return "redirect:/immeubles";
    }

    @GetMapping("/modifier/{id}")
    public String formModifier(@PathVariable Long id, Model model) {
        Immeuble immeuble = immeubleService.getImmeubleById(id);
        if (immeuble == null) {
            return "redirect:/immeubles";
        }
        model.addAttribute("immeuble", immeuble);
        return "modifierimmeuble";
    }

    @PostMapping("/modifier/{id}")
    public String modifierImmeuble(
            @PathVariable Long id,
            @ModelAttribute("immeuble") Immeuble immeuble) {
        immeuble.setId(id);
        immeubleService.saveImmeuble(immeuble);

        return "redirect:/immeubles";
    }


    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        if (immeubleService.getImmeubleById(id) != null) {
            immeubleService.deleteImmeuble(id);
        }
        return "redirect:/immeubles";
    }
}
