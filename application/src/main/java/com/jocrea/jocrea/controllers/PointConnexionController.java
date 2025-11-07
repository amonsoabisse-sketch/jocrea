/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.jocrea.jocrea.controllers;

/**
 *
 * @author DELL
 */



import com.jocrea.jocrea.service.VisiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;

@Controller
public class PointConnexionController {

    @Autowired
    private VisiteService visiteService;

    @GetMapping("/point-connexion")
    public String voirStatistiques(
            @RequestParam(value = "periode", required = false, defaultValue = "jour") String periode,
            @RequestParam(value = "utilisateur", required = false) String utilisateur,
            Model model) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = switch (periode) {
            case "semaine" -> now.minusWeeks(1);
            case "mois" -> now.minusMonths(1);
            case "trimestre" -> now.minusMonths(3);
            case "semestre" -> now.minusMonths(6);
            case "annee" -> now.minusYears(1);
            default -> now.minusDays(1);
        };

        var visites = (utilisateur != null && !utilisateur.isEmpty())
                ? visiteService.getVisitesParUtilisateur(utilisateur, start, now)
                : visiteService.getVisitesParPeriode(start, now);

        var pagesVisitees = visiteService.getPagesLesPlusVisitees(start, now);
        var utilisateurs = visiteService.getUtilisateursDistincts();
        var visiteursUniques = visiteService.getVisiteursUniques(start, now);

        model.addAttribute("visites", visites);
        model.addAttribute("pagesVisitees", pagesVisitees);
        model.addAttribute("periode", periode);
        model.addAttribute("utilisateurs", utilisateurs);
        model.addAttribute("utilisateurSel", utilisateur);
        model.addAttribute("visiteursUniques", visiteursUniques);

        return "point-connexion";
    }
}
