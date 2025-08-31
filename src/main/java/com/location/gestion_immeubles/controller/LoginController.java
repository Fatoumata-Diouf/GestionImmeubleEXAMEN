package com.location.gestion_immeubles.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }


    @GetMapping("/locataires/profil")
    public String profilPage() {
        return "profil";
    }
}
